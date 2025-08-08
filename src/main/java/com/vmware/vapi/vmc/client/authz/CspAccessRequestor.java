package com.vmware.vapi.vmc.client.authz;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.internal.protocol.client.rest.authn.FetchTokenException;
import com.vmware.vapi.internal.protocol.client.rpc.HttpRequest;
import com.vmware.vapi.internal.protocol.client.rpc.HttpResponse;
import com.vmware.vapi.internal.protocol.client.rpc.RestTransport;
import com.vmware.vapi.internal.protocol.client.rpc.http.HttpRequestImpl;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public final class CspAccessRequestor implements AccessRequestor {
   private final String authorizationUrl;

   public CspAccessRequestor(String authorizationUrl) {
      this.authorizationUrl = authorizationUrl;
   }

   public void requestAccess(RestTransport transport, ExecutionContext.SecurityContext ctx, AuthorizationResponseHandler handler) {
      if (!(ctx instanceof CspSecurityContext)) {
         handler.onError(new FetchTokenException("Refresh token is not set. ctx must be a CspSecurityContext instance"));
      } else {
         char[] refreshToken = ((CspSecurityContext)ctx).getRefreshToken();
         HttpRequest request = new HttpRequestImpl();
         request.setUrl(this.authorizationUrl);
         request.addHeader("Content-Type", "application/x-www-form-urlencoded");
         request.setBody(("refresh_token=" + new String(refreshToken)).getBytes(StandardCharsets.UTF_8));
         request.setMethod(HttpRequest.HttpMethod.POST);
         transport.execute(request, new CspAccessRequestor.TokenResponseHandler(handler));
      }
   }

   static class TokenResponseHandler implements HttpRequest.HttpResponseHandler {
      private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
      private static final String ACCESS_TOKEN_KEY = "access_token";
      private static final String EXPIRATION_KEY = "expires_in";
      private static final int EXPIRATION_DEFAULT_VALUE = 0;
      private final AuthorizationResponseHandler handler;

      public TokenResponseHandler(AuthorizationResponseHandler handler) {
         this.handler = (AuthorizationResponseHandler)Objects.requireNonNull(handler, "handler cannot be null");
      }

      public void onResult(HttpResponse response) {
         JsonNode jsonNode = null;

         try {
            jsonNode = parse(response);
         } catch (FetchTokenException var5) {
            this.handler.onError(var5);
            return;
         }

         final JsonNode tokenNode = jsonNode.get("access_token");
         final JsonNode expirationValueNode = jsonNode.get("expires_in");
         this.handler.onResult(new AccessAuthorization() {
            public int getExpiration() {
               return expirationValueNode == null ? 0 : expirationValueNode.asInt(0);
            }

            public char[] getAccessToken() {
               return tokenNode.asText().toCharArray();
            }
         });
      }

      static JsonNode parse(HttpResponse response) {
         boolean var1 = false;

         int responseStatusCode;
         try {
            responseStatusCode = response.getStatusCode();
         } catch (RuntimeException var7) {
            throw new FetchTokenException("Unable to obtain token response status", var7);
         }

         Object var2 = null;

         byte[] responseBody;
         try {
            responseBody = response.getBody();
         } catch (RuntimeException var6) {
            throw new FetchTokenException("Unable to obtain token response body", var6);
         }

         if (responseStatusCode >= 200 && responseStatusCode <= 201) {
            JsonNode jsonNode = null;

            try {
               jsonNode = OBJECT_MAPPER.readTree(responseBody);
            } catch (Exception var5) {
               throw new FetchTokenException(addBody("Unable to parse token response as JSON:", responseBody), var5);
            }

            if (jsonNode == null) {
               throw new FetchTokenException("Empty token response");
            } else {
               JsonNode tokenNode = jsonNode.get("access_token");
               if (tokenNode != null && !tokenNode.isNull()) {
                  return jsonNode;
               } else {
                  throw new FetchTokenException("Missing token");
               }
            }
         } else {
            throw new FetchTokenException(addBody("Invalid token response status: " + responseStatusCode, responseBody));
         }
      }

      private static String addBody(String message, byte[] body) {
         if (body != null && body.length != 0) {
            String bodyStr = new String(body, StandardCharsets.UTF_8);
            return message + "\n" + bodyStr;
         } else {
            return message;
         }
      }

      public void onError(Exception ex) {
         this.handler.onError(ex);
      }
   }
}

package com.vmware.vapi.internal.protocol.client.rest.authn;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vmware.vapi.protocol.HttpConfiguration;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CspTokenProvider extends HttpTokenProviderBase {
   private static final Logger logger = LoggerFactory.getLogger(CspTokenProvider.class);

   public CspTokenProvider(String url, HttpConfiguration httpConfig) {
      super(url, httpConfig);
   }

   protected HttpUriRequest buildTokenRequest(String username, String password) throws JsonProcessingException {
      logger.debug("Getting CSP authentication token using username and password.");
      Map<String, String> requestBody = new HashMap();
      requestBody.put("username", username);
      requestBody.put("password", password);
      return this.buildRequest(requestBody);
   }

   protected HttpUriRequest buildTokenRequest(String accessKey) throws JsonProcessingException {
      logger.debug("Getting CSP authentication token using access-key.");
      Map<String, String> requestBody = new HashMap();
      requestBody.put("key", accessKey);
      return this.buildRequest(requestBody);
   }

   protected String extractToken(HttpResponse response) throws IOException {
      if (response.getStatusLine().getStatusCode() != 200) {
         throw new FetchTokenException("Failed to obtain token. Received HTTP status code: " + response.getStatusLine().getStatusCode());
      } else {
         InputStream inStream = response.getEntity().getContent();
         Throwable var3 = null;

         String var6;
         try {
            ObjectMapper jsonMapper = new ObjectMapper();
            Map<String, String> result = (Map)jsonMapper.readValue(inStream, new TypeReference<Map<String, String>>() {
            });
            if (!result.containsKey("cspAuthToken")) {
               throw new FetchTokenException("Failed to obtain token. No 'cspAuthToken' property found in response.");
            }

            var6 = (String)result.get("cspAuthToken");
         } catch (Throwable var15) {
            var3 = var15;
            throw var15;
         } finally {
            if (inStream != null) {
               if (var3 != null) {
                  try {
                     inStream.close();
                  } catch (Throwable var14) {
                     var3.addSuppressed(var14);
                  }
               } else {
                  inStream.close();
               }
            }

         }

         return var6;
      }
   }

   private HttpPost buildRequest(Map<String, String> requestBody) throws JsonProcessingException {
      HttpPost request = new HttpPost(this.getUrl());
      ObjectMapper jsonMapper = new ObjectMapper();
      String requestBodyString = jsonMapper.writeValueAsString(requestBody);
      request.setEntity(new StringEntity(requestBodyString, ContentType.APPLICATION_JSON));
      return request;
   }
}

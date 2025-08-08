package com.vmware.vapi.internal.protocol.client.rest.authn;

import com.vmware.vapi.protocol.HttpConfiguration;
import java.nio.charset.StandardCharsets;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang.NotImplementedException;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.message.BasicHeader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OauthTokenProvider extends HttpTokenProviderBase {
   private static final Logger logger = LoggerFactory.getLogger(OauthTokenProvider.class);

   public OauthTokenProvider(String url, HttpConfiguration httpConfig) {
      super(url, httpConfig);
   }

   protected HttpUriRequest buildTokenRequest(String username, String password) {
      logger.debug("Getting oaut token.");
      HttpPost request = new HttpPost(this.getUrl());
      String authn = String.format("%s:%s", username, new String(password));
      String authnBase64encoded = Base64.encodeBase64String(authn.getBytes(StandardCharsets.UTF_8));
      BasicHeader header = new BasicHeader("Authorization", String.format("Basic %s", authnBase64encoded));
      request.addHeader(header);
      header = new BasicHeader("Accept", "application/json;version=5.7");
      request.addHeader(header);
      return request;
   }

   protected String extractToken(HttpResponse response) {
      Header[] headers = response.getHeaders("vchs-authorization");
      if (headers != null) {
         Header[] arr$ = headers;
         int len$ = headers.length;

         for(int i$ = 0; i$ < len$; ++i$) {
            Header header = arr$[i$];
            HeaderElement[] arr1$ = header.getElements();
            int len1$ = arr1$.length;

            for(int i1$ = 0; i1$ < len1$; ++i1$) {
               HeaderElement headerElement = arr1$[i1$];
               if (headerElement.getName() != null) {
                  return headerElement.getName();
               }
            }
         }
      }

      return null;
   }

   protected HttpUriRequest buildTokenRequest(String accessKey) throws Exception {
      throw new NotImplementedException();
   }
}

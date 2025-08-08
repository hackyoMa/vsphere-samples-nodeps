package com.vmware.vapi.internal.protocol.client.rest.authn;

import com.vmware.vapi.internal.protocol.client.rpc.http.ApacheBioHttpClientBuilder;
import com.vmware.vapi.protocol.HttpConfiguration;
import java.io.Closeable;
import java.io.IOException;
import org.apache.commons.lang.Validate;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.CloseableHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class HttpTokenProviderBase implements Closeable {
   private static final Logger logger = LoggerFactory.getLogger(HttpTokenProviderBase.class);
   private final String url;
   private final CloseableHttpClient client;

   public HttpTokenProviderBase(String url, HttpConfiguration httpConfig) {
      Validate.notNull(url);
      this.url = url;
      if (httpConfig == null) {
         httpConfig = (new HttpConfiguration.Builder()).getConfig();
      }

      this.client = (new ApacheBioHttpClientBuilder()).buildAndConfigure(httpConfig);
   }

   public void close() throws IOException {
      if (this.client != null) {
         this.client.close();
      }

   }

   public String fetchToken(String username, String password) {
      Validate.notNull(username);
      Validate.notNull(password);

      try {
         HttpUriRequest request = this.buildTokenRequest(username, password);
         CloseableHttpResponse response = this.client.execute(request);
         Throwable var5 = null;

         String var7;
         try {
            String accessToken = this.extractToken(response);
            if (accessToken == null) {
               throw new FetchTokenException("Received a 'null' token");
            }

            var7 = accessToken;
         } catch (Throwable var17) {
            var5 = var17;
            throw var17;
         } finally {
            if (response != null) {
               if (var5 != null) {
                  try {
                     response.close();
                  } catch (Throwable var16) {
                     var5.addSuppressed(var16);
                  }
               } else {
                  response.close();
               }
            }

         }

         return var7;
      } catch (Exception var19) {
         String msg = String.format("Got %s while retrieving the access token.", var19.getClass().getName());
         logger.error((String)msg, (Throwable)var19);
         throw new FetchTokenException(msg, var19);
      }
   }

   public String fetchToken(String accessKey) {
      Validate.notNull(accessKey);

      try {
         HttpUriRequest request = this.buildTokenRequest(accessKey);
         CloseableHttpResponse response = this.client.execute(request);
         Throwable var4 = null;

         String var6;
         try {
            String accessToken = this.extractToken(response);
            if (accessToken == null) {
               throw new FetchTokenException("Received a 'null' token");
            }

            var6 = accessToken;
         } catch (Throwable var16) {
            var4 = var16;
            throw var16;
         } finally {
            if (response != null) {
               if (var4 != null) {
                  try {
                     response.close();
                  } catch (Throwable var15) {
                     var4.addSuppressed(var15);
                  }
               } else {
                  response.close();
               }
            }

         }

         return var6;
      } catch (Exception var18) {
         String msg = String.format("Got %s while executing session create request.", var18.getClass().getName());
         logger.error((String)msg, (Throwable)var18);
         throw new FetchTokenException(msg, var18);
      }
   }

   protected String getUrl() {
      return this.url;
   }

   protected abstract HttpUriRequest buildTokenRequest(String var1, String var2) throws Exception;

   protected abstract HttpUriRequest buildTokenRequest(String var1) throws Exception;

   protected abstract String extractToken(HttpResponse var1) throws Exception;
}

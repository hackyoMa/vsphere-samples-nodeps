package com.vmware.vapi.internal.protocol.client.rpc;

import java.util.List;
import java.util.Map;

public interface HttpRequest {
   String getUrl();

   void setUrl(String var1);

   HttpRequest.HttpMethod getMethod();

   void setMethod(HttpRequest.HttpMethod var1);

   byte[] getBody();

   void setBody(byte[] var1);

   Map<String, List<String>> getHeaders();

   void setHeaders(Map<String, List<String>> var1);

   void addHeader(String var1, String var2);

   public interface HttpResponseHandler {
      void onResult(HttpResponse var1);

      void onError(Exception var1);
   }

   public static enum HttpMethod {
      GET,
      HEAD,
      POST,
      PUT,
      PATCH,
      DELETE,
      OPTIONS;
   }
}

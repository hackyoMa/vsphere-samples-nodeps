package com.vmware.vapi.internal.protocol.client.rpc.http;

import com.vmware.vapi.internal.protocol.client.rpc.HttpRequest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang.Validate;

public class HttpRequestImpl implements HttpRequest {
   private String url;
   private HttpRequest.HttpMethod method;
   private Map<String, List<String>> headers = new HashMap();
   private byte[] body;

   public String getUrl() {
      return this.url;
   }

   public void setUrl(String url) {
      Validate.notNull(url);
      this.url = url;
   }

   public HttpRequest.HttpMethod getMethod() {
      return this.method;
   }

   public void setMethod(HttpRequest.HttpMethod method) {
      Validate.notNull(method);
      this.method = method;
   }

   public byte[] getBody() {
      return this.body;
   }

   public void setBody(byte[] body) {
      this.body = body;
   }

   public Map<String, List<String>> getHeaders() {
      return this.headers;
   }

   public void setHeaders(Map<String, List<String>> headers) {
      this.headers = headers;
   }

   public void addHeader(String name, String value) {
      Validate.notNull(name);
      Validate.notNull(value);
      Utils.addListEntryToMapOfLists(name, value, this.headers);
   }

   public int hashCode() {
      int result = 31 + Arrays.hashCode(this.body);
      result = 31 * result + (this.headers == null ? 0 : this.headers.hashCode());
      result = 31 * result + (this.method == null ? 0 : this.method.hashCode());
      result = 31 * result + (this.url == null ? 0 : this.url.hashCode());
      return result;
   }

   public boolean equals(Object obj) {
      if (this == obj) {
         return true;
      } else if (obj == null) {
         return false;
      } else if (this.getClass() != obj.getClass()) {
         return false;
      } else {
         HttpRequestImpl other = (HttpRequestImpl)obj;
         if (!Arrays.equals(this.body, other.body)) {
            return false;
         } else {
            if (this.headers == null) {
               if (other.headers != null) {
                  return false;
               }
            } else if (!this.headers.equals(other.headers)) {
               return false;
            }

            if (this.method != other.method) {
               return false;
            } else {
               if (this.url == null) {
                  if (other.url != null) {
                     return false;
                  }
               } else if (!this.url.equals(other.url)) {
                  return false;
               }

               return true;
            }
         }
      }
   }
}

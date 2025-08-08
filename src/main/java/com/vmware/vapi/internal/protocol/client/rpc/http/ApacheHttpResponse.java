package com.vmware.vapi.internal.protocol.client.rpc.http;

import com.vmware.vapi.internal.protocol.client.rpc.HttpResponse;
import com.vmware.vapi.internal.util.io.IoUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.StatusLine;

public class ApacheHttpResponse implements HttpResponse {
   private final org.apache.http.HttpResponse response;

   public ApacheHttpResponse(org.apache.http.HttpResponse response) {
      this.response = response;
   }

   public int getStatusCode() {
      StatusLine statusLine = this.response.getStatusLine();
      if (statusLine != null) {
         return statusLine.getStatusCode();
      } else {
         throw new RuntimeException();
      }
   }

   public Map<String, List<String>> getHeaders() {
      Map<String, List<String>> headers = new HashMap();
      Header[] arr$ = this.response.getAllHeaders();
      int len$ = arr$.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         Header header = arr$[i$];
         Utils.addListEntryToMapOfLists(header.getName(), header.getValue(), headers);
      }

      return headers;
   }

   public byte[] getBody() {
      HttpEntity entity = this.response.getEntity();
      if (entity != null) {
         try {
            InputStream contentStream = entity.getContent();
            Throwable var3 = null;

            byte[] var4;
            try {
               var4 = IoUtil.readAll(contentStream);
            } catch (Throwable var15) {
               var3 = var15;
               throw var15;
            } finally {
               if (contentStream != null) {
                  if (var3 != null) {
                     try {
                        contentStream.close();
                     } catch (Throwable var14) {
                        var3.addSuppressed(var14);
                     }
                  } else {
                     contentStream.close();
                  }
               }

            }

            return var4;
         } catch (IllegalStateException var17) {
            throw new RuntimeException(var17);
         } catch (IOException var18) {
            throw new RuntimeException(var18);
         }
      } else {
         return null;
      }
   }
}

package com.vmware.vapi.internal.protocol.client.rpc.http;

import com.vmware.vapi.internal.protocol.client.rpc.HttpRequest;
import com.vmware.vapi.internal.protocol.client.rpc.RestTransport;
import com.vmware.vapi.protocol.HttpConfiguration;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import org.apache.commons.lang.Validate;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpOptions;
import org.apache.http.client.methods.HttpPatch;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.message.BasicHeader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApacheClientRestTransport implements RestTransport {
   private static final Logger logger = LoggerFactory.getLogger(ApacheClientRestTransport.class);
   private final CloseableHttpClient httpClient;

   ApacheClientRestTransport(HttpConfiguration httpConfig) {
      this.httpClient = (new ApacheBioHttpClientBuilder()).buildAndConfigure(httpConfig);
   }

   public ApacheClientRestTransport(CloseableHttpClient httpClient) {
      this.httpClient = httpClient;
   }

   public void execute(HttpRequest request, HttpRequest.HttpResponseHandler responseHandler) {
      Validate.notNull(request.getUrl(), "Url of request is null. Cannot execute it.");
      Validate.notNull(request.getMethod(), "Method of request is null. Cannot execute it.");
      HttpUriRequest apacheRequest = this.createRequest(request);
      Iterator i$ = request.getHeaders().entrySet().iterator();

      while(i$.hasNext()) {
         Entry<String, List<String>> headersForName = (Entry)i$.next();
         Iterator i1$ = ((List)headersForName.getValue()).iterator();

         while(i1$.hasNext()) {
            String value = (String)i1$.next();
            Header header = new BasicHeader((String)headersForName.getKey(), value);
            apacheRequest.addHeader(header);
         }
      }

      if (apacheRequest instanceof HttpEntityEnclosingRequest && request.getBody() != null) {
         HttpEntityEnclosingRequest entityEnclosingRequest = (HttpEntityEnclosingRequest)apacheRequest;
         HttpEntity requestEntity = new ByteArrayEntity(request.getBody());
         entityEnclosingRequest.setEntity(requestEntity);
      }

      try {
         HttpResponse response = this.httpClient.execute(apacheRequest);
         responseHandler.onResult(new ApacheHttpResponse(response));
      } catch (IOException var9) {
         responseHandler.onError(new RuntimeException(var9));
      } catch (RuntimeException var10) {
         responseHandler.onError(var10);
      }

   }

   public void close() throws IOException {
      this.httpClient.close();
   }

   private HttpUriRequest createRequest(HttpRequest request) {
      switch(request.getMethod()) {
      case GET:
         return new HttpGet(request.getUrl());
      case HEAD:
         return new HttpHead(request.getUrl());
      case POST:
         return new HttpPost(request.getUrl());
      case PUT:
         return new HttpPut(request.getUrl());
      case DELETE:
         return new HttpDelete(request.getUrl());
      case OPTIONS:
         return new HttpOptions(request.getUrl());
      case PATCH:
         return new HttpPatch(request.getUrl());
      default:
         IllegalArgumentException e = new IllegalArgumentException("Unsupported HTTP method requested: " + request.getMethod());
         logger.error((String)e.getMessage(), (Throwable)e);
         throw e;
      }
   }
}

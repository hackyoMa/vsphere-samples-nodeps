package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.protocol.client.rpc.HttpRequest;
import com.vmware.vapi.internal.protocol.client.rpc.http.HttpRequestImpl;
import com.vmware.vapi.internal.protocol.client.rpc.http.ProcessorManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import org.apache.commons.lang.Validate;

public class RestClientApiProvider extends ProcessorManager implements ApiProvider {
   private RequestExecutor requestExecutor;
   private RequestBuilderFactory requestBuilderFactory;

   public RestClientApiProvider(RequestExecutor requestExecutor, RequestBuilderFactory requestBuilderFactory) {
      Validate.notNull(requestExecutor);
      Validate.notNull(requestBuilderFactory);
      this.requestExecutor = requestExecutor;
      this.requestBuilderFactory = requestBuilderFactory;
   }

   public void invoke(String serviceId, String operationId, DataValue input, ExecutionContext ctx, AsyncHandle<MethodResult> asyncHandle) {
      Validate.notNull(serviceId);
      Validate.notNull(operationId);
      Validate.notNull(input);
      Validate.notNull(ctx);
      Validate.notNull(asyncHandle);
      RequestBuilder reqBuilder = this.requestBuilderFactory.createRequestBuilder(serviceId, operationId);
      if (reqBuilder == null) {
         throw new RuntimeException();
      } else {
         StructValue inputStruct = (StructValue)input;
         HttpRequest request = this.buildHttpRequest(reqBuilder, inputStruct);
         this.runRequestProcessors(serviceId, operationId, request, inputStruct, ctx);
         this.requestExecutor.execute(serviceId, operationId, request, ctx, asyncHandle);
      }
   }

   private HttpRequest buildHttpRequest(RequestBuilder requestBuilder, StructValue inputStruct) {
      HttpRequest request = new HttpRequestImpl();
      request.setUrl(requestBuilder.buildUrl(inputStruct));
      request.setBody(requestBuilder.buildBody(inputStruct));
      request.setMethod(requestBuilder.getMethod());
      Iterator i$ = requestBuilder.buildHeaders(inputStruct).entrySet().iterator();

      while(i$.hasNext()) {
         Entry<String, List<String>> headers = (Entry)i$.next();
         String headerName = (String)headers.getKey();
         Iterator j$ = ((List)headers.getValue()).iterator();

         while(j$.hasNext()) {
            String headerValue = (String)j$.next();
            request.addHeader(headerName, headerValue);
         }
      }

      return request;
   }

   private void runRequestProcessors(String serviceId, String operationId, HttpRequest request, StructValue inputStruct, ExecutionContext ctx) {
      this.handle(serviceId, operationId, request, inputStruct, ctx);
   }
}

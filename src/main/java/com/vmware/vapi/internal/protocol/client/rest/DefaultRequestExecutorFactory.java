package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.internal.protocol.client.rpc.HttpRequest;
import com.vmware.vapi.internal.protocol.client.rpc.HttpResponse;
import com.vmware.vapi.internal.protocol.client.rpc.RestTransport;
import java.util.Objects;

public class DefaultRequestExecutorFactory implements RequestExecutorFactory {
   public RequestExecutor createRequestExecutor(RestTransport transport, ResponseParser parser) {
      return new DefaultRequestExecutorFactory.DefaultRequestExecutor(transport, parser);
   }

   public static class DefaultHttpResponseHandler implements HttpRequest.HttpResponseHandler {
      protected final ResponseParser parser;
      protected final String serviceId;
      protected final String operationId;
      protected final AsyncHandle<MethodResult> asyncHandle;

      public DefaultHttpResponseHandler(ResponseParser parser, String serviceId, String operationId, AsyncHandle<MethodResult> asyncHandle) {
         this.parser = (ResponseParser)Objects.requireNonNull(parser);
         this.serviceId = (String)Objects.requireNonNull(serviceId);
         this.operationId = (String)Objects.requireNonNull(operationId);
         this.asyncHandle = (AsyncHandle)Objects.requireNonNull(asyncHandle);
      }

      public void onResult(HttpResponse response) {
         this.asyncHandle.setResult(this.parser.parse(this.serviceId, this.operationId, response));
      }

      public void onError(Exception ex) {
         this.asyncHandle.setError(new RuntimeException("Cannot execute request", ex));
      }
   }

   private static class DefaultRequestExecutor implements RequestExecutor {
      private final RestTransport transport;
      private final ResponseParser parser;

      DefaultRequestExecutor(RestTransport transport, ResponseParser parser) {
         this.transport = transport;
         this.parser = parser;
      }

      public void execute(String serviceId, String operationId, HttpRequest request, ExecutionContext ctx, AsyncHandle<MethodResult> asyncHandle) {
         this.transport.execute((HttpRequest)Objects.requireNonNull(request), new DefaultRequestExecutorFactory.DefaultHttpResponseHandler(this.parser, serviceId, operationId, asyncHandle));
      }
   }
}

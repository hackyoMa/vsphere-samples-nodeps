package com.vmware.vapi.internal.protocol.client.msg.json;

import com.vmware.vapi.client.exception.MessageProtocolException;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.internal.core.abort.AbortHandle;
import com.vmware.vapi.internal.core.abort.AbortHandleProvider;
import com.vmware.vapi.internal.protocol.client.rpc.CorrelatingClient;
import com.vmware.vapi.internal.protocol.common.Util;
import com.vmware.vapi.internal.protocol.common.json.JsonApiRequest;
import com.vmware.vapi.internal.protocol.common.json.JsonApiResponse;
import com.vmware.vapi.internal.protocol.common.json.JsonBaseResponse;
import com.vmware.vapi.internal.protocol.common.json.JsonConstants;
import com.vmware.vapi.internal.protocol.common.json.JsonInvokeParams;
import com.vmware.vapi.internal.protocol.common.json.JsonInvokeRequestParams2;
import com.vmware.vapi.internal.protocol.common.json.JsonMsgDeserializer2;
import com.vmware.vapi.internal.protocol.common.json.JsonMsgSerializer2;
import com.vmware.vapi.internal.protocol.common.json.JsonProgressResponse;
import com.vmware.vapi.internal.protocol.common.msg.JsonMessageProtocolExceptionTranslator;
import com.vmware.vapi.internal.util.io.IoUtil;
import com.vmware.vapi.internal.util.io.ReleasableInputStream;
import com.vmware.vapi.protocol.ClientConfiguration;
import com.vmware.vapi.protocol.Constants;
import com.vmware.vapi.protocol.RequestProcessor;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class JsonApiProvider implements ApiProvider {
   private static final String UTF8_CHARSET = "UTF-8";
   private static Logger logger = LoggerFactory.getLogger(JsonApiProvider.class);
   private final JsonMsgSerializer2 jsonSerializer2;
   private final JsonMsgDeserializer2 jsonDeserializer2;
   private final List<RequestProcessor> processorChain;
   private final CorrelatingClient client;

   public JsonApiProvider(CorrelatingClient client, ClientConfiguration config) {
      this.client = client;
      if (config == null) {
         config = (new ClientConfiguration.Builder()).getConfig();
      }

      this.processorChain = Collections.unmodifiableList(config.getRequestProcessors());
      this.jsonSerializer2 = new JsonMsgSerializer2();
      this.jsonDeserializer2 = new JsonMsgDeserializer2();
   }

   private void sendRequest(Object jsonRequestObj, Map<String, Object> processorMetaData, AbortHandle abortHandle, CorrelatingClient.ResponseCallback cb) {
      if (!Util.checkRequestAborted(abortHandle, cb)) {
         byte[] jsonRequest = this.jsonSerializer2.serialize(jsonRequestObj);

         RequestProcessor proc;
         for(Iterator i$ = this.processorChain.iterator(); i$.hasNext(); jsonRequest = proc.process(jsonRequest, processorMetaData, (RequestProcessor.Request)null)) {
            proc = (RequestProcessor)i$.next();
            if (Util.checkRequestAborted(abortHandle, cb)) {
               return;
            }
         }

         if (logger.isDebugEnabled() && Constants.shouldLogRawRequestResponse()) {
            try {
               String jsonRequestString = new String(jsonRequest, "UTF-8");
               logger.debug((String)"JSON request: {}", (Object)jsonRequestString);
            } catch (UnsupportedEncodingException var8) {
               logger.debug((String)"Cound not decode JSON request", (Throwable)var8);
            }
         }

         logger.debug((String)"Sending request of size: {}", (Object)jsonRequest.length);
         InputStream requestAsByteIS = new ByteArrayInputStream(jsonRequest);
         InputStream releasableRequest = new ReleasableInputStream(requestAsByteIS);
         this.client.send(releasableRequest, jsonRequest.length, abortHandle, cb);
      }
   }

   private String generateUUID() {
      return UUID.randomUUID().toString();
   }

   private void checkResponseId(JsonBaseResponse response, String UUID) {
      String responseId = response.getId();
      if (!responseId.equals(UUID)) {
         throw new MessageProtocolException("UUID mismatch in getProviderIdentifier");
      }
   }

   private CorrelatingClient.ResponseCallback decorateCallbackWithExceptionTranslation(final CorrelatingClient.ResponseCallback cb) {
      return new CorrelatingClient.ResponseCallback() {
         public void received(InputStream response) {
            try {
               cb.received(response);
            } catch (Exception var3) {
               throw JsonMessageProtocolExceptionTranslator.translate(var3);
            }
         }

         public void failed(RuntimeException error) {
            try {
               cb.failed(error);
            } catch (Exception var3) {
               throw JsonMessageProtocolExceptionTranslator.translate(var3);
            }
         }
      };
   }

   public void invoke(String serviceId, String operationId, DataValue input, ExecutionContext ctx, AsyncHandle<MethodResult> asyncHandle) {
      AbortHandle requestAbortHandle = asyncHandle instanceof AbortHandleProvider ? ((AbortHandleProvider)asyncHandle).getAbortHandle() : null;
      final String UUID = this.generateUUID();
      AsyncHandle<MethodResult> resultHandle = asyncHandle;
      if (requestAbortHandle != null) {
         resultHandle = this.createSetOnceAsyncHandleWrapper(asyncHandle);
      }

      JsonInvokeParams jsonInvokeParams = new JsonInvokeRequestParams2(serviceId, operationId, ctx, input);
      JsonApiRequest jsonApiRequest = new JsonApiRequest(UUID, jsonInvokeParams);
      CorrelatingClient.ResponseCallback cb = this.decorateCallbackWithExceptionTranslation(new JsonApiProvider.ResponseCallbackImpl<MethodResult>(resultHandle, requestAbortHandle) {
         protected MethodResult decodeResponse(JsonApiResponse jsonResponse) {
            JsonApiProvider.this.checkResponseId(jsonResponse, UUID);
            return jsonResponse.getResult();
         }
      });

      try {
         Map<String, Object> metadata = new HashMap();
         metadata.put("security_context", jsonInvokeParams.getCtx().retrieveSecurityContext());
         this.sendRequest(jsonApiRequest, metadata, requestAbortHandle, cb);
      } catch (RuntimeException var13) {
         resultHandle.setError(JsonMessageProtocolExceptionTranslator.translate(var13));
      }

   }

   private AsyncHandle<MethodResult> createSetOnceAsyncHandleWrapper(final AsyncHandle<MethodResult> asyncHandle) {
      return new AsyncHandle<MethodResult>() {
         private AtomicBoolean isCompleted = new AtomicBoolean(false);

         public void updateProgress(DataValue progress) {
            asyncHandle.updateProgress(progress);
         }

         public void setResult(MethodResult result) {
            if (this.isCompleted.compareAndSet(false, true)) {
               asyncHandle.setResult(result);
            }

         }

         public synchronized void setError(RuntimeException error) {
            if (this.isCompleted.compareAndSet(false, true)) {
               asyncHandle.setError(error);
            }

         }
      };
   }

   private abstract class ResponseCallbackImpl<T> implements CorrelatingClient.ResponseCallback {
      private final AsyncHandle<T> asyncHandle;
      private final AbortHandle abortHandle;

      ResponseCallbackImpl(AsyncHandle<T> asyncHandle, AbortHandle abortHandle) {
         this.asyncHandle = asyncHandle;
         this.abortHandle = abortHandle;
      }

      public void failed(RuntimeException error) {
         this.asyncHandle.setError(JsonMessageProtocolExceptionTranslator.translate(error));
      }

      public void received(InputStream response) {
         if (JsonApiProvider.logger.isDebugEnabled() && Constants.shouldLogRawRequestResponse()) {
            try {
               byte[] responseBytes = IoUtil.readAll((InputStream)response);
               String responseText = new String(responseBytes, "UTF-8");
               JsonApiProvider.logger.debug((String)"JSON response: {}", (Object)responseText);
               response = new ByteArrayInputStream(responseBytes);
            } catch (IOException var5) {
               JsonApiProvider.logger.debug((String)"Could not log JSON response", (Throwable)var5);
            }
         }

         if (!Util.checkRequestAborted(this.abortHandle, this)) {
            T result = null;
            DataValue progress = null;
            JsonBaseResponse jsonObj = this.deseralizeResponse((InputStream)response);
            if (jsonObj instanceof JsonProgressResponse) {
               progress = ((JsonProgressResponse)jsonObj).retrieveProgress();
            } else {
               if (!(jsonObj instanceof JsonApiResponse)) {
                  throw new RuntimeException("Unknown JsonBaseResponse sub-type");
               }

               result = this.decodeResponse((JsonApiResponse)jsonObj);
            }

            if (!Util.checkRequestAborted(this.abortHandle, this)) {
               if (progress != null) {
                  this.asyncHandle.updateProgress(progress);
               } else {
                  this.asyncHandle.setResult(result);
               }

            }
         }
      }

      private JsonBaseResponse deseralizeResponse(InputStream response) {
         return JsonApiProvider.this.jsonDeserializer2.responseDeserialize(response, JsonConstants.RequestType.invoke);
      }

      protected abstract T decodeResponse(JsonApiResponse var1);
   }
}

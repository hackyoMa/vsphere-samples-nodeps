package com.vmware.vapi.protocol.server.msg.json;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.internal.protocol.common.json.JsonApiRequest;
import com.vmware.vapi.internal.protocol.common.json.JsonApiResponse;
import com.vmware.vapi.internal.protocol.common.json.JsonBaseRequest;
import com.vmware.vapi.internal.protocol.common.json.JsonBaseResponse;
import com.vmware.vapi.internal.protocol.common.json.JsonDeserializer;
import com.vmware.vapi.internal.protocol.common.json.JsonError;
import com.vmware.vapi.internal.protocol.common.json.JsonErrorResponse;
import com.vmware.vapi.internal.protocol.common.json.JsonInvalidDataValueException;
import com.vmware.vapi.internal.protocol.common.json.JsonInvalidMethodException;
import com.vmware.vapi.internal.protocol.common.json.JsonInvalidMethodParamsException;
import com.vmware.vapi.internal.protocol.common.json.JsonInvalidRequest;
import com.vmware.vapi.internal.protocol.common.json.JsonInvokeParams;
import com.vmware.vapi.internal.protocol.common.json.JsonInvokeRequestParams2;
import com.vmware.vapi.internal.protocol.common.json.JsonMsgDeserializer2;
import com.vmware.vapi.internal.protocol.common.json.JsonMsgSerializer2;
import com.vmware.vapi.internal.protocol.common.json.JsonProgressResponse;
import com.vmware.vapi.internal.protocol.common.json.JsonSerializer;
import com.vmware.vapi.internal.security.SecurityUtil;
import com.vmware.vapi.internal.util.io.IoUtil;
import com.vmware.vapi.protocol.Constants;
import com.vmware.vapi.protocol.RequestProcessor;
import com.vmware.vapi.protocol.server.rpc.RequestReceiver;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class JsonServerConnection implements RequestReceiver {
   private static Logger logger = LoggerFactory.getLogger(JsonServerConnection.class);
   private final ApiProvider provider;
   private final JsonSerializer jsonSerializer2;
   private final JsonDeserializer jsonDeserializer2;
   private final List<RequestProcessor> processorChain;
   private static final int INVALID_PARAMS_CODE = -32602;
   private static final int INVALID_REQUEST_CODE = -32600;
   private static final int METHOD_NOT_FOUND_CODE = -32601;
   private static final int INTERNAL_JSONRPC_ERROR_CODE = -32603;
   private static final String INVALID_PARAMS_MSG = "Invalid params";
   private static final String INVALID_REQUEST_MSG = "Invalid Request";
   private static final String METHOD_NOT_FOUND_MSG = "Method not found";
   private static final String INTERNAL_JSONRPC_ERROR_MSG = "Internal error";
   private static final String UTF8_CHARSET = "UTF-8";

   public JsonServerConnection(ApiProvider provider, List<RequestProcessor> processorChain) {
      Validate.notNull(provider);
      Validate.notNull(processorChain);
      this.provider = provider;
      this.jsonDeserializer2 = new JsonMsgDeserializer2();
      this.jsonSerializer2 = new JsonMsgSerializer2();
      this.processorChain = Collections.unmodifiableList(processorChain);
   }

   public void requestReceived(InputStream request, RequestReceiver.TransportContext transport) throws IOException {
      Validate.notNull(request);
      Validate.notNull(transport);
      byte[] buffer = IoUtil.readAll(request);
      if (buffer.length == 0) {
         logger.error("Empty request");
         JsonBaseResponse response = this.createErrorResponse((String)null, -32600, "Invalid Request", "Empty request");
         this.sendResponse((JsonBaseResponse)response, transport, true);
      } else {
         logger.debug((String)"Received request of size: {}", (Object)buffer.length);
         String jsonRpcRequest = new String(buffer, "UTF-8");
         if (logger.isDebugEnabled() && Constants.shouldLogRawRequestResponse()) {
            logger.debug((String)"JSON request: {}", (Object)jsonRpcRequest);
         }

         JsonBaseRequest jsonRpcRequestObj = null;
         JsonBaseResponse errorResponse = null;
         String id = null;
         HashMap procMetaData = new HashMap();

         try {
            logger.debug("Deserializing JSON request");
            jsonRpcRequestObj = this.jsonDeserializer2.requestDeserialize(jsonRpcRequest);

            RequestProcessor proc;
            for(Iterator i$ = this.processorChain.iterator(); i$.hasNext(); buffer = proc.process(buffer, procMetaData, this.convert((JsonInvokeRequestParams2)((JsonInvokeRequestParams2)((JsonApiRequest)jsonRpcRequestObj).getParams())))) {
               proc = (RequestProcessor)i$.next();
               logger.debug((String)"Execution request pre-processor {}", (Object)proc.toString());
            }
         } catch (JsonInvalidMethodParamsException var11) {
            logger.debug((String)"Invalid parameters: {}", (Object)var11.getMessage(), (Object)var11);
            errorResponse = this.createErrorResponse(var11.getId(), -32602, "Invalid params", var11.getMessage());
         } catch (JsonInvalidRequest var12) {
            logger.debug((String)"Invalid JSON request: {}", (Object)var12.getMsg(), (Object)var12);
            errorResponse = this.createErrorResponse((String)null, -32600, "Invalid Request", var12.getMsg());
         } catch (JsonInvalidDataValueException var13) {
            logger.debug((String)"Invalid DataValue JSON detected in request: {}", (Object)var13.getMessage(), (Object)var13);
            errorResponse = this.createErrorResponse((String)null, -32600, "Invalid Request", var13.getMessage());
         } catch (JsonInvalidMethodException var14) {
            logger.debug((String)"Method not found: {}", (Object)var14.getMsg(), (Object)var14);
            errorResponse = this.createErrorResponse(var14.getId(), -32601, "Method not found", var14.getMsg());
         } catch (Exception var15) {
            logger.debug((String)"JSON-RPC error", (Throwable)var15);
            errorResponse = this.createErrorResponse((String)null, -32603, "Internal error", var15.getMessage());
         } catch (Throwable var16) {
            logger.error("Severe internal error", var16);
            errorResponse = this.createErrorResponse((String)null, -32603, "Internal error", var16.getMessage());
         }

         if (errorResponse != null) {
            logger.error((String)"Stop processing invalid JSON request: {}", (Object)jsonRpcRequest);
            this.sendResponse((JsonBaseResponse)errorResponse, transport, true);
         } else {
            id = jsonRpcRequestObj.getId();
            logger.debug((String)"Processing JSON request with id {} for method {}", (Object)jsonRpcRequestObj.getId(), (Object)jsonRpcRequestObj.getMethod());
            if (jsonRpcRequestObj instanceof JsonApiRequest) {
               this.processApiRequest((JsonApiRequest)jsonRpcRequestObj, id, procMetaData, transport);
            }
         }

      }
   }

   private void sendResponse(JsonBaseResponse response, RequestReceiver.TransportContext transport, boolean isFinal) {
      Object var4 = null;

      byte[] jsonResponse;
      try {
         jsonResponse = this.jsonSerializer2.serialize(response);
      } catch (RuntimeException var6) {
         logger.warn((String)"Failed to serialize JSON response", (Throwable)var6);
         return;
      }

      this.dumpResponse(jsonResponse);
      this.sendResponse(jsonResponse, transport, isFinal);
   }

   private void dumpResponse(byte[] jsonResponse) {
      if (logger.isDebugEnabled() && Constants.shouldLogRawRequestResponse()) {
         try {
            String strJsonResponse = new String(jsonResponse, "UTF-8");
            logger.debug((String)"JSON response: {}", (Object)strJsonResponse);
         } catch (UnsupportedEncodingException var3) {
            logger.error((String)"JSON response is not valid UTF-8", (Throwable)var3);
         }
      }

   }

   private void processApiRequest(JsonApiRequest jsonApiRequest, final String id, Map<String, Object> procMetaData, RequestReceiver.TransportContext transport) {
      JsonInvokeParams invokeParams = jsonApiRequest.getParams();
      ExecutionContext parsedCtx = invokeParams.getCtx();
      ExecutionContext.SecurityContext securityCtx = this.updateSecurityContext(procMetaData, parsedCtx.retrieveSecurityContext());
      ExecutionContext ctx = this.buildExecutionContext(parsedCtx.retrieveApplicationData(), securityCtx, transport.getRequestContext());
      AsyncHandle<MethodResult> cb = new JsonServerConnection.AsyncHandleImpl<MethodResult>(transport, id, true) {
         protected JsonBaseResponse toJson(MethodResult result) {
            return new JsonApiResponse(id, result);
         }
      };
      JsonInvokeRequestParams2 invokeRequestParams2 = (JsonInvokeRequestParams2)invokeParams;
      this.provider.invoke(invokeRequestParams2.getServiceId(), invokeRequestParams2.getOperationId(), invokeRequestParams2.getInput(), ctx, cb);
   }

   private ExecutionContext buildExecutionContext(ExecutionContext.ApplicationData appData, ExecutionContext.SecurityContext secCtx, RequestReceiver.RequestContext reqCtx) {
      if (reqCtx.getUserAgent() != null) {
         Map<String, String> appDataValues = new HashMap(appData.getAllProperties());
         appDataValues.put("$userAgent", reqCtx.getUserAgent());
         appData = new ExecutionContext.ApplicationData(appDataValues);
      }

      return new ExecutionContext(appData, secCtx);
   }

   private ExecutionContext.SecurityContext updateSecurityContext(Map<String, Object> procMetaData, ExecutionContext.SecurityContext requestCtx) {
      assert procMetaData != null;

      ExecutionContext.SecurityContext updatedCtx = requestCtx;
      Object procSecCtx = procMetaData.get("security_processor_metadata");
      HashMap props;
      if (procSecCtx != null && procSecCtx instanceof Map) {
         props = new HashMap();
         if (requestCtx != null) {
            props.putAll(requestCtx.getAllProperties());
         }

         props.put("security_processor_metadata", procSecCtx);
         updatedCtx = SecurityUtil.createDefaultSecurityContext(props);
      } else if (requestCtx != null && requestCtx.getProperty("security_processor_metadata") != null) {
         if (logger.isDebugEnabled()) {
            logger.debug("Removed {security_processor_metadata," + requestCtx.getProperty("security_processor_metadata") + "} key/value pair from the security context");
         }

         props = new HashMap();
         props.putAll(requestCtx.getAllProperties());
         props.remove("security_processor_metadata");
         updatedCtx = SecurityUtil.createDefaultSecurityContext(props);
      }

      return updatedCtx;
   }

   private void sendResponse(byte[] resp, RequestReceiver.TransportContext transport, boolean isFinal) {
      int respSize = resp.length;

      try {
         logger.debug((String)"Sending JSON response of size {}", (Object)respSize);
         transport.send(new ByteArrayInputStream(resp), resp.length, isFinal);
      } catch (IOException var6) {
         logger.error((String)"Unable to send JSON response", (Throwable)var6);
      }

   }

   private JsonErrorResponse createErrorResponse(String id, int code, String message, String data) {
      JsonError jsonError = new JsonError(code, message, data);
      return new JsonErrorResponse(id, jsonError);
   }

   private RequestProcessor.Request convert(JsonInvokeRequestParams2 params) {
      return new RequestProcessor.Request(params.getServiceId(), params.getOperationId(), params.getCtx(), params.getInput());
   }

   private abstract class AsyncHandleImpl<T> extends AsyncHandle<T> {
      private final RequestReceiver.TransportContext transport;
      private final String id;
      private final boolean sendProgressUpdates;

      AsyncHandleImpl(RequestReceiver.TransportContext transport, String id, boolean sendProgressUpdates) {
         Validate.notNull(transport);
         Validate.notNull(id);
         this.transport = transport;
         this.id = id;
         this.sendProgressUpdates = sendProgressUpdates;
      }

      public void updateProgress(DataValue progress) {
         if (this.sendProgressUpdates) {
            JsonServerConnection.this.sendResponse((JsonBaseResponse)(new JsonProgressResponse(this.id, progress)), this.transport, false);
         } else {
            JsonServerConnection.logger.debug((String)"Skipping progress update for request with id {}", (Object)this.id);
         }

      }

      public void setResult(T result) {
         Object jsonObj;
         try {
            jsonObj = this.toJson(result);
         } catch (RuntimeException var4) {
            JsonServerConnection.logger.error((String)"Result for request with id {} could not be converted to JSON", (Object)this.id, (Object)var4);
            jsonObj = JsonServerConnection.this.createErrorResponse((String)null, -32603, "Internal error", var4.getMessage());
         }

         JsonServerConnection.this.sendResponse((JsonBaseResponse)jsonObj, this.transport, true);
      }

      public void setError(RuntimeException error) {
         JsonServerConnection.logger.error((String)"Provider returned error for request with id {}", (Object)this.id, (Object)error);
         JsonErrorResponse jsonObj = JsonServerConnection.this.createErrorResponse((String)null, -32603, "Internal error", error.getMessage());
         JsonServerConnection.this.sendResponse((JsonBaseResponse)jsonObj, this.transport, true);
      }

      protected abstract JsonBaseResponse toJson(T var1);
   }
}

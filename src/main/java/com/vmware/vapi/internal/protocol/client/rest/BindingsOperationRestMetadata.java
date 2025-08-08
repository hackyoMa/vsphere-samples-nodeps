package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.protocol.client.rpc.HttpRequest;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang.Validate;

public class BindingsOperationRestMetadata implements OperationRestMetadata {
   private final OperationDef operationDef;

   public BindingsOperationRestMetadata(OperationDef operationDef) {
      Validate.notNull(operationDef);
      this.operationDef = operationDef;
   }

   public Map<String, String> getPathVariablesToFieldNames() {
      return this.operationDef.getPathVariableInfo() == null ? Collections.emptyMap() : this.operationDef.getPathVariableInfo();
   }

   public Map<String, String> getRequestParamsToFieldNames() {
      return this.operationDef.getRequestParamInfo() == null ? Collections.emptyMap() : this.operationDef.getRequestParamInfo();
   }

   public Map<String, String> getRequestHeadersToFieldNames() {
      return this.operationDef.getHeadersInfo() == null ? Collections.emptyMap() : this.operationDef.getHeadersInfo();
   }

   public HttpRequest.HttpMethod getMethod() {
      return HttpRequest.HttpMethod.valueOf(this.operationDef.getHttpMethod());
   }

   public String getUrlTemplate() {
      return this.operationDef.getUrlTemplate();
   }

   public String getRequestBodyFieldName() {
      return this.operationDef.getRequestBodyFieldName();
   }

   public String getAccept() {
      return this.operationDef.getAcceptHeaderValue();
   }

   public String getContentType() {
      return this.operationDef.getContentTypeHeaderValue();
   }

   public Map<String, List<String>> getFixedHeaders() {
      return Collections.emptyMap();
   }
}

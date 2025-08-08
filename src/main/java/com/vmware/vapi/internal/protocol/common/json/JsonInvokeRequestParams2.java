package com.vmware.vapi.internal.protocol.common.json;

import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.data.DataValue;

public class JsonInvokeRequestParams2 implements JsonInvokeParams {
   private final String serviceId;
   private final String operationId;
   private final ExecutionContext ctx;
   private final DataValue input;

   public JsonInvokeRequestParams2(String serviceId, String operationId, ExecutionContext ctx, DataValue input) {
      this.serviceId = serviceId;
      this.operationId = operationId;
      this.ctx = ctx;
      this.input = input;
   }

   public String getServiceId() {
      return this.serviceId;
   }

   public String getOperationId() {
      return this.operationId;
   }

   public ExecutionContext getCtx() {
      return this.ctx;
   }

   public DataValue getInput() {
      return this.input;
   }
}

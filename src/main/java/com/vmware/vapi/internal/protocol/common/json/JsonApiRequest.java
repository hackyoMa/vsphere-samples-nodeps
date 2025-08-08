package com.vmware.vapi.internal.protocol.common.json;

public final class JsonApiRequest extends JsonBaseRequest {
   private final JsonInvokeParams params;

   public JsonApiRequest(String id, JsonInvokeParams params) {
      super(id, JsonConstants.RequestType.invoke);
      this.params = params;
   }

   public JsonInvokeParams getParams() {
      return this.params;
   }
}

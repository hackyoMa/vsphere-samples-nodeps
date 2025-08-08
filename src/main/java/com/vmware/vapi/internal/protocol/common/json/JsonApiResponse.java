package com.vmware.vapi.internal.protocol.common.json;

import com.vmware.vapi.core.MethodResult;

public final class JsonApiResponse extends JsonBaseResponse {
   private MethodResult result;

   public JsonApiResponse(String id, MethodResult result) {
      super(id);
      this.result = result;
   }

   public MethodResult getResult() {
      return this.result;
   }

   public void setResult(MethodResult result) {
      this.result = result;
   }
}

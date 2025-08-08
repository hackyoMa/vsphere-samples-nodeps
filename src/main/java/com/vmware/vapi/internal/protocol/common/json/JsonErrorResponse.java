package com.vmware.vapi.internal.protocol.common.json;

public final class JsonErrorResponse extends JsonBaseResponse {
   private final JsonError error;

   public JsonErrorResponse(String id, JsonError error) {
      super(id);
      this.error = error;
   }

   public JsonError getError() {
      return this.error;
   }
}

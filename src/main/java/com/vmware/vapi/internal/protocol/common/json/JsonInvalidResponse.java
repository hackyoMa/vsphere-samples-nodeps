package com.vmware.vapi.internal.protocol.common.json;

public final class JsonInvalidResponse extends Exception {
   private static final long serialVersionUID = 1L;
   private final String message;
   private String jsonErrorCode;
   private String data;

   public JsonInvalidResponse(String message) {
      this.message = message;
   }

   public JsonInvalidResponse(String message, String jsonErrorCode, String data) {
      this.message = message;
      this.jsonErrorCode = jsonErrorCode;
      this.data = data;
   }

   public String getMessage() {
      return this.message;
   }

   public String getJsonErrorCode() {
      return this.jsonErrorCode;
   }

   public String getData() {
      return this.data;
   }
}

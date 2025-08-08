package com.vmware.vapi.internal.protocol.common.json;

public final class JsonInvalidMethodException extends Exception {
   private static final long serialVersionUID = 1L;
   private final String id;
   private final String jsonMethod;
   private final String message;

   public JsonInvalidMethodException(String id, String jsonMethod, String message) {
      this.id = id;
      this.jsonMethod = jsonMethod;
      this.message = message;
   }

   public String getId() {
      return this.id;
   }

   public String getJsonMethod() {
      return this.jsonMethod;
   }

   public String getMsg() {
      return this.message;
   }
}

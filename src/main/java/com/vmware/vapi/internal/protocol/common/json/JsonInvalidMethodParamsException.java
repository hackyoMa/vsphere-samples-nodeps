package com.vmware.vapi.internal.protocol.common.json;

public final class JsonInvalidMethodParamsException extends RuntimeException {
   private static final long serialVersionUID = 1L;
   private final String id;

   public JsonInvalidMethodParamsException(String id, String message) {
      super(message);
      this.id = id;
   }

   public String getId() {
      return this.id;
   }
}

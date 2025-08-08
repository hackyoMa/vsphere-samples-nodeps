package com.vmware.vapi.internal.protocol.common.json;

public class JsonInvalidDataValueException extends RuntimeException {
   private static final long serialVersionUID = 1L;

   public JsonInvalidDataValueException(String message) {
      super(message);
   }
}

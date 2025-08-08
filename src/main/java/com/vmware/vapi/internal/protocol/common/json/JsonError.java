package com.vmware.vapi.internal.protocol.common.json;

import org.apache.commons.lang.Validate;

public final class JsonError {
   private final int code;
   private final String message;
   private final String data;

   public JsonError(int code, String message) {
      this(code, message, (String)null);
   }

   public JsonError(int code, String message, String data) {
      Validate.notNull(message);
      this.code = code;
      this.message = message;
      this.data = data;
   }

   public int getCode() {
      return this.code;
   }

   public String getMessage() {
      return this.message;
   }

   public String getData() {
      return this.data;
   }
}

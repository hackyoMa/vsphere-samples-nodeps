package com.vmware.vapi.internal.protocol.common.json;

import org.apache.commons.lang.Validate;

public final class JsonInvalidRequest extends Exception {
   private static final long serialVersionUID = 1L;
   private final String id;
   private final String message;

   public JsonInvalidRequest(String message, String id) {
      super(message);
      Validate.notNull(message);
      this.message = message;
      this.id = id;
   }

   public String getId() {
      return this.id;
   }

   public String getMsg() {
      return this.message;
   }
}

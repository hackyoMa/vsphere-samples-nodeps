package com.vmware.vapi.core;

import com.vmware.vapi.data.ErrorValue;
import org.apache.commons.lang.Validate;

public final class ErrorValueException extends RuntimeException {
   private static final long serialVersionUID = 1L;
   private final ErrorValue errorValue;

   public ErrorValueException(ErrorValue errorValue) {
      Validate.notNull(errorValue);
      this.errorValue = errorValue;
   }

   public ErrorValue getErrorValue() {
      return this.errorValue;
   }

   public String toString() {
      return this.errorValue.toString();
   }
}

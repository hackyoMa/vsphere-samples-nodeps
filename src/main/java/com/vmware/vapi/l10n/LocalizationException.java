package com.vmware.vapi.l10n;

public class LocalizationException extends RuntimeException {
   private static final long serialVersionUID = -2577754558849837898L;

   LocalizationException(String msg) {
      super(msg);
   }

   LocalizationException(String msg, Throwable cause) {
      super(msg, cause);
   }
}

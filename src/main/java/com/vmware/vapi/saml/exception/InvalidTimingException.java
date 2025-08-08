package com.vmware.vapi.saml.exception;

import com.vmware.vapi.saml.BundleMessageSource;

public final class InvalidTimingException extends InvalidTokenException {
   private static final long serialVersionUID = -3532637964719201310L;

   public InvalidTimingException(String message) {
      super(message);
   }

   public InvalidTimingException(String message, Throwable cause) {
      super(message, cause);
   }

   public InvalidTimingException(String message, BundleMessageSource.Key messageKey, Throwable cause, Object... messageDetails) {
      super(message, messageKey, cause, messageDetails);
   }
}

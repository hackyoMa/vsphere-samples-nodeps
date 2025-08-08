package com.vmware.vapi.saml.exception;

import com.vmware.vapi.saml.BundleMessageSource;

public final class MalformedTokenException extends InvalidTokenException {
   private static final long serialVersionUID = 6355024792039464203L;

   public MalformedTokenException(String message) {
      super(message);
   }

   public MalformedTokenException(String message, Throwable cause) {
      super(message, cause);
   }

   public MalformedTokenException(String message, BundleMessageSource.Key messageKey, Throwable cause, Object... messageDetails) {
      super(message, messageKey, cause, messageDetails);
   }
}

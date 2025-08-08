package com.vmware.vapi.saml.exception;

import com.vmware.vapi.saml.BundleMessageSource;

public abstract class InvalidTokenException extends SsoException {
   private static final long serialVersionUID = -7205272177400202564L;

   public InvalidTokenException(String message) {
      super(message);
   }

   public InvalidTokenException(String message, Throwable cause) {
      super(message, cause);
   }

   public InvalidTokenException(String message, BundleMessageSource.Key messageKey, Throwable cause, Object... messageDetails) {
      super(message, messageKey, cause, messageDetails);
   }
}

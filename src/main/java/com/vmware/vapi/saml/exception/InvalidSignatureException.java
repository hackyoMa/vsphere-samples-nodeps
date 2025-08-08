package com.vmware.vapi.saml.exception;

import com.vmware.vapi.saml.BundleMessageSource;

public final class InvalidSignatureException extends InvalidTokenException {
   private static final long serialVersionUID = -5079962095665524671L;

   public InvalidSignatureException(String message) {
      super(message);
   }

   public InvalidSignatureException(String message, Throwable cause) {
      super(message, cause);
   }

   public InvalidSignatureException(String message, BundleMessageSource.Key messageKey, Throwable cause) {
      super(message, messageKey, cause);
   }
}

package com.vmware.vapi.internal.saml.exception;

import com.vmware.vapi.saml.exception.SsoException;

public class ParserException extends SsoException {
   private static final long serialVersionUID = 3496772333648099824L;

   public ParserException(String message) {
      super(message);
   }

   public ParserException(String message, Throwable cause) {
      super(message, cause);
   }
}

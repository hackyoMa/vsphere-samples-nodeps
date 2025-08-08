package com.vmware.vapi.saml.exception;

import com.vmware.vapi.saml.BundleMessageSource;

public abstract class SsoException extends Exception {
   private static final long serialVersionUID = -6028904116919319752L;
   private final BundleMessageSource.Key _messageKey;
   private final Object[] _messageDetails;

   public SsoException(String message) {
      super(message);
      this._messageKey = null;
      this._messageDetails = null;
   }

   public SsoException(String message, BundleMessageSource.Key messageKey, Throwable cause, Object... messageDetails) {
      super(message, cause);
      this._messageKey = messageKey;
      this._messageDetails = messageDetails;
   }

   public SsoException(String message, Throwable cause) {
      this(message, (BundleMessageSource.Key)null, cause);
   }

   public BundleMessageSource.Key getMessageKey() {
      return this._messageKey;
   }

   public Object[] getMessageDetails() {
      return this._messageDetails;
   }
}

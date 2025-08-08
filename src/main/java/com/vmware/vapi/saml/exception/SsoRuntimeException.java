package com.vmware.vapi.saml.exception;

import com.vmware.vapi.saml.BundleMessageSource;

public abstract class SsoRuntimeException extends RuntimeException {
   private final BundleMessageSource.Key _messageKey;
   private final Object[] _messageDetails;
   private static final long serialVersionUID = -5890144949620014726L;

   public SsoRuntimeException(String message) {
      super(message);
      this._messageKey = null;
      this._messageDetails = null;
   }

   public SsoRuntimeException(String message, BundleMessageSource.Key messageKey, Throwable cause, Object... messageDetails) {
      super(message, cause);
      this._messageKey = messageKey;
      this._messageDetails = messageDetails;
   }

   public SsoRuntimeException(String message, Throwable cause) {
      this(message, (BundleMessageSource.Key)null, cause);
   }

   public BundleMessageSource.Key getMessageKey() {
      return this._messageKey;
   }

   public Object[] getMessageDetails() {
      return this._messageDetails;
   }
}

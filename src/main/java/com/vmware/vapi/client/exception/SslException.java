package com.vmware.vapi.client.exception;

public class SslException extends TransportProtocolException {
   private static final long serialVersionUID = 6643126255155085879L;

   public SslException() {
   }

   public SslException(String message) {
      super(message);
   }

   public SslException(String message, Throwable cause) {
      super(message, cause);
   }

   public SslException(Throwable cause) {
      super(cause);
   }
}

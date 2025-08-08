package com.vmware.vapi.client.exception;

public class ConnectionException extends TransportProtocolException {
   private static final long serialVersionUID = -3021031199739951875L;

   public ConnectionException() {
   }

   public ConnectionException(String message) {
      super(message);
   }

   public ConnectionException(String message, Throwable cause) {
      super(message, cause);
   }

   public ConnectionException(Throwable cause) {
      super(cause);
   }
}

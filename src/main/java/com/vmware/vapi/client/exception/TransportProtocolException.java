package com.vmware.vapi.client.exception;

public class TransportProtocolException extends ClientException {
   private static final long serialVersionUID = 2917317527811471735L;

   public TransportProtocolException() {
   }

   public TransportProtocolException(String message) {
      super(message);
   }

   public TransportProtocolException(String message, Throwable cause) {
      super(message, cause);
   }

   public TransportProtocolException(Throwable cause) {
      super(cause);
   }
}

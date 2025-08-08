package com.vmware.vapi.client.exception;

public class MessageProtocolException extends ClientException {
   private static final long serialVersionUID = 4065598567590376283L;

   public MessageProtocolException() {
   }

   public MessageProtocolException(String message) {
      super(message);
   }

   public MessageProtocolException(String message, Throwable cause) {
      super(message, cause);
   }

   public MessageProtocolException(Throwable cause) {
      super(cause);
   }
}

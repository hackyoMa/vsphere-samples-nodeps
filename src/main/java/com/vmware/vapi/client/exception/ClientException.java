package com.vmware.vapi.client.exception;

public class ClientException extends RuntimeException {
   private static final long serialVersionUID = 7364442005238834232L;

   public ClientException() {
   }

   public ClientException(String msg) {
      super(msg);
   }

   public ClientException(Throwable cause) {
      super(cause);
   }

   public ClientException(String message, Throwable cause) {
      super(message, cause);
   }
}

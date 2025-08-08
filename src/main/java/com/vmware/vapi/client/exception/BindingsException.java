package com.vmware.vapi.client.exception;

public class BindingsException extends ClientException {
   private static final long serialVersionUID = 5717942971518325092L;

   public BindingsException() {
   }

   public BindingsException(String message) {
      super(message);
   }

   public BindingsException(String message, Throwable cause) {
      super(message, cause);
   }

   public BindingsException(Throwable cause) {
      super(cause);
   }
}

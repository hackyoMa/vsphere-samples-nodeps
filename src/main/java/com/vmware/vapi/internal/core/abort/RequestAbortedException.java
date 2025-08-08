package com.vmware.vapi.internal.core.abort;

public class RequestAbortedException extends RuntimeException {
   private static final long serialVersionUID = 5933445719526828926L;

   public RequestAbortedException() {
   }

   public RequestAbortedException(String message) {
      super(message);
   }

   public RequestAbortedException(String message, Throwable cause) {
      super(message, cause);
   }

   public RequestAbortedException(Throwable cause) {
      super(cause);
   }
}

package com.vmware.vapi.protocol.server.rpc.http;

public class InternalException extends RuntimeException {
   private static final long serialVersionUID = 0L;

   public InternalException() {
   }

   public InternalException(String msg) {
      super(msg);
   }

   public InternalException(Throwable cause) {
      super(cause);
   }
}

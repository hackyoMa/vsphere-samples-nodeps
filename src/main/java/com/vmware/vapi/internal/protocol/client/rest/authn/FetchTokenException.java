package com.vmware.vapi.internal.protocol.client.rest.authn;

public class FetchTokenException extends RuntimeException {
   public FetchTokenException(String message) {
      super(message);
   }

   public FetchTokenException(String message, Throwable cause) {
      super(message, cause);
   }
}

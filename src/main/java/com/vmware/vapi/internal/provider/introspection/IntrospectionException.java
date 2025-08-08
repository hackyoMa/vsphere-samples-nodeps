package com.vmware.vapi.internal.provider.introspection;

import com.vmware.vapi.CoreException;
import com.vmware.vapi.Message;

public final class IntrospectionException extends CoreException {
   private static final long serialVersionUID = 491103921260302858L;

   public IntrospectionException(Message message, Throwable cause) {
      super(message, cause);
   }

   public IntrospectionException(Message message) {
      this((Message)message, (Throwable)null);
   }

   public IntrospectionException(String messageId, String... args) {
      super(messageId, args);
   }
}

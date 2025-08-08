package com.vmware.vapi.bindings.convert;

import com.vmware.vapi.CoreException;
import com.vmware.vapi.Message;

public class ConverterException extends CoreException {
   private static final long serialVersionUID = 5678375627629115732L;

   public ConverterException(Message message, Throwable cause) {
      super(message, cause);
   }

   public ConverterException(Message message) {
      super(message);
   }

   public ConverterException(String messageId, String... args) {
      super(messageId, args);
   }
}

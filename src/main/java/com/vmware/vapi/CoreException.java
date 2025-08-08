package com.vmware.vapi;

import java.util.LinkedList;
import java.util.List;

public class CoreException extends RuntimeException {
   private static final long serialVersionUID = -2630694780348150752L;
   private Message message;

   public CoreException(Message message, Throwable cause) {
      super(message.toString(), cause);
      this.message = message;
   }

   public CoreException(Message message) {
      this((Message)message, (Throwable)null);
   }

   public CoreException(String messageId, String... args) {
      this(MessageFactory.getMessage(messageId, args));
   }

   public List<Message> getExceptionMessages() {
      List<Message> messages = new LinkedList();

      for(Object exc = this; exc != null && exc instanceof CoreException; exc = ((Throwable)exc).getCause()) {
         messages.add(((CoreException)exc).message);
      }

      return messages;
   }
}

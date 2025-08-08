package com.vmware.vapi;

import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.std.StandardDataFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ErrorValueFactory {
   public static ErrorValue buildErrorValue(String errorName, String msgId, String... msgArgs) {
      return StandardDataFactory.createErrorValueForMessages(errorName, Arrays.asList(MessageFactory.getMessage(msgId, msgArgs)));
   }

   public static ErrorValue buildErrorValue(String errorName, Message... messages) {
      return StandardDataFactory.createErrorValueForMessages(errorName, Arrays.asList(messages));
   }

   public static ErrorValue buildErrorValue(String errorName, List<Message> messages) {
      return StandardDataFactory.createErrorValueForMessages(errorName, messages);
   }

   public static ErrorValue buildErrorValue(String errorName, Message mainMessage, List<Message> details) {
      List<Message> errMessages = new ArrayList(details.size() + 1);
      errMessages.add(mainMessage);
      errMessages.addAll(details);
      return buildErrorValue(errorName, (List)errMessages);
   }
}

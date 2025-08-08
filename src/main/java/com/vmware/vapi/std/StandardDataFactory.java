package com.vmware.vapi.std;

import com.vmware.vapi.CoreException;
import com.vmware.vapi.Message;
import com.vmware.vapi.data.DataDefinition;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.DynamicStructDefinition;
import com.vmware.vapi.data.ErrorDefinition;
import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.data.ListDefinition;
import com.vmware.vapi.data.ListValue;
import com.vmware.vapi.data.OptionalDefinition;
import com.vmware.vapi.data.OptionalValue;
import com.vmware.vapi.data.StringDefinition;
import com.vmware.vapi.data.StringValue;
import com.vmware.vapi.data.StructDefinition;
import com.vmware.vapi.data.StructValue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang.Validate;

public class StandardDataFactory {
   public static final String ALREADY_EXISTS = "com.vmware.vapi.std.errors.already_exists";
   public static final String INTERNAL_SERVER_ERROR = "com.vmware.vapi.std.errors.internal_server_error";
   public static final String OPERATION_NOT_FOUND = "com.vmware.vapi.std.errors.operation_not_found";
   public static final String INVALID_ARGUMENT = "com.vmware.vapi.std.errors.invalid_argument";
   public static final String NOT_FOUND = "com.vmware.vapi.std.errors.not_found";
   public static final String UNAUTHENTICATED = "com.vmware.vapi.std.errors.unauthenticated";
   public static final String UNEXPECTED_INPUT = "com.vmware.vapi.std.errors.unexpected_input";
   public static final String MESSAGE_STRUCT_NAME = "com.vmware.vapi.std.localizable_message";
   public static final String ID_FIELD_NAME = "id";
   public static final String DEFAUL_MSG_FIELD_NAME = "default_message";
   public static final String ARGS_FIELD_NAME = "args";
   public static final String MESSAGES_FIELD_NAME = "messages";
   public static final String DATA_FIELD_NAME = "data";
   private static StructDefinition locMessageDef;
   public static final Map<String, DataDefinition> STANDARD_ERROR_FIELDS;

   public static StructDefinition getLocalizableMessageDefinition() {
      return locMessageDef;
   }

   public static ErrorDefinition createStandardErrorDefinition(String errorName) {
      return new ErrorDefinition(errorName, STANDARD_ERROR_FIELDS);
   }

   public static ErrorValue createErrorValueForMessages(String errorName, List<Message> messages) {
      return createErrorValueForMessages(createStandardErrorDefinition(errorName), messages);
   }

   public static ErrorValue createErrorValueForMessages(ErrorDefinition errorDef, List<Message> messages) {
      Validate.notNull(errorDef);
      Validate.notNull(messages);
      if (messages.size() < 1) {
         throw new IllegalArgumentException("The messages parameter must contain at least 1 message");
      } else {
         try {
            if (messages.contains((Object)null)) {
               throw new IllegalArgumentException("null message detected");
            }
         } catch (NullPointerException var5) {
         }

         ListValue msgListValue = new ListValue();
         Iterator i$ = messages.iterator();

         while(i$.hasNext()) {
            Message m = (Message)i$.next();
            msgListValue.add(convertMessageToDataValue(m));
         }

         ErrorValue result = errorDef.newInstance();
         result.setField("messages", msgListValue);
         result.setField("data", OptionalValue.UNSET);
         return result;
      }
   }

   private static StructValue convertMessageToDataValue(Message msg) {
      StructDefinition resultDef = getLocalizableMessageDefinition();
      StructValue result = resultDef.newInstance();
      result.setField("id", msg.getId());
      result.setField("default_message", msg.getDefaultMessage());
      result.setField("args", convertArgsToDataValue(msg.getArgs()));
      return result;
   }

   private static DataValue convertArgsToDataValue(String[] args) {
      ListValue result = new ListValue();
      if (args != null) {
         String[] arr$ = args;
         int len$ = args.length;

         for(int i$ = 0; i$ < len$; ++i$) {
            String argument = arr$[i$];
            result.add(new StringValue(argument));
         }
      }

      return result;
   }

   public static List<Message> getMessagesFromErrorValue(StructValue error) {
      try {
         ListValue messageList = error.getList("messages");
         List<Message> result = new ArrayList();
         Iterator i$ = messageList.iterator();

         while(i$.hasNext()) {
            DataValue messageStruct = (DataValue)i$.next();
            result.add(buildLegacyMessage((StructValue)messageStruct));
         }

         return result;
      } catch (CoreException var5) {
         return Collections.emptyList();
      }
   }

   private static Message buildLegacyMessage(StructValue messageStruct) {
      String id = messageStruct.getString("id");
      String defaultMessage = messageStruct.getString("default_message");
      ListValue argsList = messageStruct.getList("args");
      List<String> stringArgsList = argsList.getStringList();
      return new Message(id, defaultMessage, (String[])stringArgsList.toArray(new String[stringArgsList.size()]));
   }

   static {
      Map<String, DataDefinition> msgFields = new HashMap();
      msgFields.put("id", StringDefinition.getInstance());
      msgFields.put("default_message", StringDefinition.getInstance());
      msgFields.put("args", new ListDefinition(StringDefinition.getInstance()));
      locMessageDef = new StructDefinition("com.vmware.vapi.std.localizable_message", msgFields);
      STANDARD_ERROR_FIELDS = new HashMap();
      STANDARD_ERROR_FIELDS.put("messages", new ListDefinition(locMessageDef));
      STANDARD_ERROR_FIELDS.put("data", new OptionalDefinition(DynamicStructDefinition.getInstance()));
   }
}

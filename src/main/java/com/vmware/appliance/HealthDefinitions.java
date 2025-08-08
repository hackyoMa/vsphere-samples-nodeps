package com.vmware.appliance;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HealthDefinitions {
   public static final StructType __messagesInput = __messagesInputInit();
   public static final Type __messagesOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return StructDefinitions.notification;
      }
   });
   public static final OperationDef __messagesDef = __messagesDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __messagesInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("item", new IdType("com.vmware.appliance.health"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __messagesDefInit() {
      OperationDef operationDef = new OperationDef("messages", "/appliance/health/{item}/messages", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("item", "item");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__messagesDef);
   }
}

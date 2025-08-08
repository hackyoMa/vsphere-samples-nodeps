package com.vmware.appliance.recovery.backup;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PartsDefinitions {
   public static final StructType localizableMessage = localizableMessageInit();
   public static final StructType part = partInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return PartsDefinitions.part;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new IntegerType();
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType localizableMessageInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_message", new StringType());
      details = new StructType.FieldNameDetails("default_message", "defaultMessage", "getDefaultMessage", "setDefaultMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("args", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("args", "args", "getArgs", "setArgs");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.parts.localizable_message", fields, PartsTypes.LocalizableMessage.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType partInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new IdType("com.vmware.appliance.recovery.backup.parts"));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new TypeReference<StructType>() {
         public StructType resolve() {
            return PartsDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new TypeReference<StructType>() {
         public StructType resolve() {
            return PartsDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("selected_by_default", new BooleanType());
      details = new StructType.FieldNameDetails("selected_by_default", "selectedByDefault", "getSelectedByDefault", "setSelectedByDefault");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("optional", new BooleanType());
      details = new StructType.FieldNameDetails("optional", "optional", "getOptional", "setOptional");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.parts.part", fields, PartsTypes.Part.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/appliance/recovery/backup/parts", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("id", new IdType("com.vmware.appliance.recovery.backup.parts"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/recovery/backup/parts/{id}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("id", "id");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef, __getDef);
   }
}

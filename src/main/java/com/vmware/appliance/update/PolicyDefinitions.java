package com.vmware.appliance.update;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SecretType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PolicyDefinitions {
   public static final StructType time = timeInit();
   public static final StructType info = infoInit();
   public static final StructType config = configInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return PolicyDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __setInput = __setInputInit();
   public static final Type __setOutput = new VoidType();
   public static final OperationDef __setDef = __setDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType timeInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("day", new EnumType("com.vmware.appliance.update.policy.day_of_week", PolicyTypes.DayOfWeek.class));
      details = new StructType.FieldNameDetails("day", "day", "getDay", "setDay");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hour", new IntegerType());
      details = new StructType.FieldNameDetails("hour", "hour", "getHour", "setHour");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("minute", new IntegerType());
      details = new StructType.FieldNameDetails("minute", "minute", "getMinute", "setMinute");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.update.policy.time", fields, PolicyTypes.Time.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("custom_URL", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("custom_URL", "customURL", "getCustomURL", "setCustomURL");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_URL", new StringType());
      details = new StructType.FieldNameDetails("default_URL", "defaultURL", "getDefaultURL", "setDefaultURL");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("username", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("username", "username", "getUsername", "setUsername");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("check_schedule", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return PolicyDefinitions.time;
         }
      }));
      details = new StructType.FieldNameDetails("check_schedule", "checkSchedule", "getCheckSchedule", "setCheckSchedule");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("auto_stage", new BooleanType());
      details = new StructType.FieldNameDetails("auto_stage", "autoStage", "getAutoStage", "setAutoStage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("auto_update", new BooleanType());
      details = new StructType.FieldNameDetails("auto_update", "autoUpdate", "getAutoUpdate", "setAutoUpdate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("manual_control", new BooleanType());
      details = new StructType.FieldNameDetails("manual_control", "manualControl", "getManualControl", "setManualControl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.update.policy.info", fields, PolicyTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType configInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("custom_URL", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("custom_URL", "customURL", "getCustomURL", "setCustomURL");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("username", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("username", "username", "getUsername", "setUsername");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("password", "password", "getPassword", "setPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("check_schedule", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return PolicyDefinitions.time;
         }
      }));
      details = new StructType.FieldNameDetails("check_schedule", "checkSchedule", "getCheckSchedule", "setCheckSchedule");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("auto_stage", new BooleanType());
      details = new StructType.FieldNameDetails("auto_stage", "autoStage", "getAutoStage", "setAutoStage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.update.policy.config", fields, PolicyTypes.Config.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/update/policy", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __setInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("policy", new TypeReference<StructType>() {
         public StructType resolve() {
            return PolicyDefinitions.config;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __setDefInit() {
      OperationDef operationDef = new OperationDef("set", "/appliance/update/policy", "PUT", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __setDef);
   }
}

package com.vmware.appliance.system;

import com.vmware.vapi.bindings.type.DoubleType;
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

public class TimeDefinitions {
   public static final StructType systemTimeStruct = systemTimeStructInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return TimeDefinitions.systemTimeStruct;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType systemTimeStructInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("seconds_since_epoch", new DoubleType());
      details = new StructType.FieldNameDetails("seconds_since_epoch", "secondsSinceEpoch", "getSecondsSinceEpoch", "setSecondsSinceEpoch");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("date", new StringType());
      details = new StructType.FieldNameDetails("date", "date", "getDate", "setDate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("time", new StringType());
      details = new StructType.FieldNameDetails("time", "time", "getTime", "setTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("timezone", new StringType());
      details = new StructType.FieldNameDetails("timezone", "timezone", "getTimezone", "setTimezone");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.system.time.system_time_struct", fields, TimeTypes.SystemTimeStruct.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/system/time", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef);
   }
}

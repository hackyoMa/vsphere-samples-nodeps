package com.vmware.appliance;

import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.OptionalType;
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

public class ShutdownDefinitions {
   public static final StructType shutdownConfig = shutdownConfigInit();
   public static final StructType __cancelInput = __cancelInputInit();
   public static final Type __cancelOutput = new VoidType();
   public static final OperationDef __cancelDef = __cancelDefInit();
   public static final StructType __poweroffInput = __poweroffInputInit();
   public static final Type __poweroffOutput = new VoidType();
   public static final OperationDef __poweroffDef = __poweroffDefInit();
   public static final StructType __rebootInput = __rebootInputInit();
   public static final Type __rebootOutput = new VoidType();
   public static final OperationDef __rebootDef = __rebootDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return ShutdownDefinitions.shutdownConfig;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType shutdownConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("shutdown_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("shutdown_time", "shutdownTime", "getShutdownTime", "setShutdownTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("action", new StringType());
      details = new StructType.FieldNameDetails("action", "action", "getAction", "setAction");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("reason", new StringType());
      details = new StructType.FieldNameDetails("reason", "reason", "getReason", "setReason");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.shutdown.shutdown_config", fields, ShutdownTypes.ShutdownConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __cancelInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __cancelDefInit() {
      OperationDef operationDef = new OperationDef("cancel", "/appliance/shutdown/cancel", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __poweroffInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("delay", new IntegerType());
      fields.put("reason", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __poweroffDefInit() {
      OperationDef operationDef = new OperationDef("poweroff", "/appliance/shutdown/poweroff", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __rebootInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("delay", new IntegerType());
      fields.put("reason", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __rebootDefInit() {
      OperationDef operationDef = new OperationDef("reboot", "/appliance/shutdown/reboot", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/shutdown", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__cancelDef, __poweroffDef, __rebootDef, __getDef);
   }
}

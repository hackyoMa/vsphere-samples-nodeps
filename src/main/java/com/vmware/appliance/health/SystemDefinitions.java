package com.vmware.appliance.health;

import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SystemDefinitions {
   public static final StructType __lastcheckInput = __lastcheckInputInit();
   public static final Type __lastcheckOutput = new DateTimeType();
   public static final OperationDef __lastcheckDef = __lastcheckDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new EnumType("com.vmware.appliance.health.system.health_level", SystemTypes.HealthLevel.class);
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __lastcheckInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __lastcheckDefInit() {
      OperationDef operationDef = new OperationDef("lastcheck", "/appliance/health/system/lastcheck", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/health/system", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__lastcheckDef, __getDef);
   }
}

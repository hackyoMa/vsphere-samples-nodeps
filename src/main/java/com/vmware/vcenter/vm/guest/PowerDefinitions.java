package com.vmware.vcenter.vm.guest;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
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

public class PowerDefinitions {
   public static final StructType info = infoInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return PowerDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __shutdownInput = __shutdownInputInit();
   public static final Type __shutdownOutput = new VoidType();
   public static final OperationDef __shutdownDef = __shutdownDefInit();
   public static final StructType __rebootInput = __rebootInputInit();
   public static final Type __rebootOutput = new VoidType();
   public static final OperationDef __rebootDef = __rebootDefInit();
   public static final StructType __standbyInput = __standbyInputInit();
   public static final Type __standbyOutput = new VoidType();
   public static final OperationDef __standbyDef = __standbyDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("state", new EnumType("com.vmware.vcenter.vm.guest.power.state", PowerTypes.State.class));
      details = new StructType.FieldNameDetails("state", "state", "getState", "setState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("operations_ready", new BooleanType());
      details = new StructType.FieldNameDetails("operations_ready", "operationsReady", "getOperationsReady", "setOperationsReady");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.guest.power.info", fields, PowerTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/guest/power", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __shutdownInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __shutdownDefInit() {
      OperationDef operationDef = new OperationDef("shutdown", "/vcenter/vm/{vm}/guest/power", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __rebootInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __rebootDefInit() {
      OperationDef operationDef = new OperationDef("reboot", "/vcenter/vm/{vm}/guest/power", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __standbyInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __standbyDefInit() {
      OperationDef operationDef = new OperationDef("standby", "/vcenter/vm/{vm}/guest/power", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __shutdownDef, __rebootDef, __standbyDef);
   }
}

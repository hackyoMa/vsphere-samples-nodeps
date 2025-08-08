package com.vmware.vcenter.vm;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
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
   public static final StructType __startInput = __startInputInit();
   public static final Type __startOutput = new VoidType();
   public static final OperationDef __startDef = __startDefInit();
   public static final StructType __stopInput = __stopInputInit();
   public static final Type __stopOutput = new VoidType();
   public static final OperationDef __stopDef = __stopDefInit();
   public static final StructType __suspendInput = __suspendInputInit();
   public static final Type __suspendOutput = new VoidType();
   public static final OperationDef __suspendDef = __suspendDefInit();
   public static final StructType __resetInput = __resetInputInit();
   public static final Type __resetOutput = new VoidType();
   public static final OperationDef __resetDef = __resetDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("state", new EnumType("com.vmware.vcenter.vm.power.state", PowerTypes.State.class));
      details = new StructType.FieldNameDetails("state", "state", "getState", "setState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("clean_power_off", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("clean_power_off", "cleanPowerOff", "getCleanPowerOff", "setCleanPowerOff");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("POWERED_OFF", Arrays.asList(new UnionValidator.FieldData("clean_power_off", false)));
      caseFields.put("POWERED_ON", Arrays.asList());
      caseFields.put("SUSPENDED", Arrays.asList());
      validators.add(new UnionValidator("state", caseFields));
      return new StructType("com.vmware.vcenter.vm.power.info", fields, PowerTypes.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/power", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __startInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __startDefInit() {
      OperationDef operationDef = new OperationDef("start", "/vcenter/vm/{vm}/power/start", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __stopInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __stopDefInit() {
      OperationDef operationDef = new OperationDef("stop", "/vcenter/vm/{vm}/power/stop", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __suspendInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __suspendDefInit() {
      OperationDef operationDef = new OperationDef("suspend", "/vcenter/vm/{vm}/power/suspend", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __resetInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __resetDefInit() {
      OperationDef operationDef = new OperationDef("reset", "/vcenter/vm/{vm}/power/reset", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __startDef, __stopDef, __suspendDef, __resetDef);
   }
}

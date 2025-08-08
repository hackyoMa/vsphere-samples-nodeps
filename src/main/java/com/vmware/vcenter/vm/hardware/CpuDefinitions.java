package com.vmware.vcenter.vm.hardware;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.OptionalType;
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

public class CpuDefinitions {
   public static final StructType info = infoInit();
   public static final StructType updateSpec = updateSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return CpuDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final OperationDef __updateDef = __updateDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("count", new IntegerType());
      details = new StructType.FieldNameDetails("count", "count", "getCount", "setCount");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cores_per_socket", new IntegerType());
      details = new StructType.FieldNameDetails("cores_per_socket", "coresPerSocket", "getCoresPerSocket", "setCoresPerSocket");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hot_add_enabled", new BooleanType());
      details = new StructType.FieldNameDetails("hot_add_enabled", "hotAddEnabled", "getHotAddEnabled", "setHotAddEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hot_remove_enabled", new BooleanType());
      details = new StructType.FieldNameDetails("hot_remove_enabled", "hotRemoveEnabled", "getHotRemoveEnabled", "setHotRemoveEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.cpu.info", fields, CpuTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("count", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("count", "count", "getCount", "setCount");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cores_per_socket", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("cores_per_socket", "coresPerSocket", "getCoresPerSocket", "setCoresPerSocket");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hot_add_enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("hot_add_enabled", "hotAddEnabled", "getHotAddEnabled", "setHotAddEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hot_remove_enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("hot_remove_enabled", "hotRemoveEnabled", "getHotRemoveEnabled", "setHotRemoveEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.cpu.update_spec", fields, CpuTypes.UpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/hardware/cpu", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return CpuDefinitions.updateSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/vcenter/vm/{vm}/hardware/cpu", "PATCH", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __updateDef);
   }
}

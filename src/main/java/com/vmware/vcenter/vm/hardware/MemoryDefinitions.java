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

public class MemoryDefinitions {
   public static final StructType info = infoInit();
   public static final StructType updateSpec = updateSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return MemoryDefinitions.info;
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
      fields.put("size_MiB", new IntegerType());
      details = new StructType.FieldNameDetails("size_MiB", "sizeMiB", "getSizeMiB", "setSizeMiB");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hot_add_enabled", new BooleanType());
      details = new StructType.FieldNameDetails("hot_add_enabled", "hotAddEnabled", "getHotAddEnabled", "setHotAddEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hot_add_increment_size_MiB", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("hot_add_increment_size_MiB", "hotAddIncrementSizeMiB", "getHotAddIncrementSizeMiB", "setHotAddIncrementSizeMiB");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hot_add_limit_MiB", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("hot_add_limit_MiB", "hotAddLimitMiB", "getHotAddLimitMiB", "setHotAddLimitMiB");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.memory.info", fields, MemoryTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("size_MiB", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("size_MiB", "sizeMiB", "getSizeMiB", "setSizeMiB");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hot_add_enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("hot_add_enabled", "hotAddEnabled", "getHotAddEnabled", "setHotAddEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.memory.update_spec", fields, MemoryTypes.UpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/hardware/memory", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return MemoryDefinitions.updateSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/vcenter/vm/{vm}/hardware/memory", "PATCH", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __updateDef);
   }
}

package com.vmware.vcenter.vm.hardware.boot;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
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

public class DeviceDefinitions {
   public static final StructType entryCreateSpec = entryCreateSpecInit();
   public static final StructType entry = entryInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return DeviceDefinitions.entry;
      }
   });
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __setInput = __setInputInit();
   public static final Type __setOutput = new VoidType();
   public static final OperationDef __setDef = __setDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType entryCreateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm.hardware.boot.device.type", DeviceTypes.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.boot.device.entry_create_spec", fields, DeviceTypes.EntryCreateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType entryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm.hardware.boot.device.type", DeviceTypes.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("nic", new OptionalType(new IdType("com.vmware.vcenter.vm.hardware.Ethernet")));
      details = new StructType.FieldNameDetails("nic", "nic", "getNic", "setNic");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disks", new OptionalType(new ListType(new IdType("com.vmware.vcenter.vm.hardware.Disk"))));
      details = new StructType.FieldNameDetails("disks", "disks", "getDisks", "setDisks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("ETHERNET", Arrays.asList(new UnionValidator.FieldData("nic", false)));
      caseFields.put("DISK", Arrays.asList(new UnionValidator.FieldData("disks", false)));
      caseFields.put("CDROM", Arrays.asList());
      caseFields.put("FLOPPY", Arrays.asList());
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.boot.device.entry", fields, DeviceTypes.Entry.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/hardware/boot/device", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __setInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("devices", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return DeviceDefinitions.entry;
         }
      }));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __setDefInit() {
      OperationDef operationDef = new OperationDef("set", "/vcenter/vm/{vm}/hardware/boot/device", "PUT", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __setDef);
   }
}

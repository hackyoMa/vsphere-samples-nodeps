package com.vmware.vcenter.vm.hardware.adapter;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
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

public class ScsiDefinitions {
   public static final StructType info = infoInit();
   public static final StructType createSpec = createSpecInit();
   public static final StructType updateSpec = updateSpecInit();
   public static final StructType summary = summaryInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return ScsiDefinitions.summary;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return ScsiDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new IdType("com.vmware.vcenter.vm.hardware.ScsiAdapter");
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final OperationDef __updateDef = __updateDefInit();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("label", new StringType());
      details = new StructType.FieldNameDetails("label", "label", "getLabel", "setLabel");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new EnumType("com.vmware.vcenter.vm.hardware.adapter.scsi.type", ScsiTypes.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("scsi", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vcenter.vm.hardware.StructDefinitions.scsiAddressInfo;
         }
      });
      details = new StructType.FieldNameDetails("scsi", "scsi", "getScsi", "setScsi");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("pci_slot_number", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("pci_slot_number", "pciSlotNumber", "getPciSlotNumber", "setPciSlotNumber");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sharing", new EnumType("com.vmware.vcenter.vm.hardware.adapter.scsi.sharing", ScsiTypes.Sharing.class));
      details = new StructType.FieldNameDetails("sharing", "sharing", "getSharing", "setSharing");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.adapter.scsi.info", fields, ScsiTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.adapter.scsi.type", ScsiTypes.Type.class)));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("bus", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("bus", "bus", "getBus", "setBus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("pci_slot_number", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("pci_slot_number", "pciSlotNumber", "getPciSlotNumber", "setPciSlotNumber");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sharing", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.adapter.scsi.sharing", ScsiTypes.Sharing.class)));
      details = new StructType.FieldNameDetails("sharing", "sharing", "getSharing", "setSharing");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.adapter.scsi.create_spec", fields, ScsiTypes.CreateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("sharing", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.adapter.scsi.sharing", ScsiTypes.Sharing.class)));
      details = new StructType.FieldNameDetails("sharing", "sharing", "getSharing", "setSharing");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.adapter.scsi.update_spec", fields, ScsiTypes.UpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("adapter", new IdType("com.vmware.vcenter.vm.hardware.ScsiAdapter"));
      details = new StructType.FieldNameDetails("adapter", "adapter", "getAdapter", "setAdapter");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.adapter.scsi.summary", fields, ScsiTypes.Summary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/vcenter/vm/{vm}/hardware/adapter/scsi", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("adapter", new IdType("com.vmware.vcenter.vm.hardware.ScsiAdapter"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/hardware/adapter/scsi/{adapter}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      operationDef.registerPathVariable("adapter", "adapter");
      return operationDef;
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return ScsiDefinitions.createSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/vcenter/vm/{vm}/hardware/adapter/scsi", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("adapter", new IdType("com.vmware.vcenter.vm.hardware.ScsiAdapter"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return ScsiDefinitions.updateSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/vcenter/vm/{vm}/hardware/adapter/scsi/{adapter}", "PATCH", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      operationDef.registerPathVariable("adapter", "adapter");
      return operationDef;
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("adapter", new IdType("com.vmware.vcenter.vm.hardware.ScsiAdapter"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/vcenter/vm/{vm}/hardware/adapter/scsi/{adapter}", "DELETE", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      operationDef.registerPathVariable("adapter", "adapter");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef, __getDef, __createDef, __updateDef, __deleteDef);
   }
}

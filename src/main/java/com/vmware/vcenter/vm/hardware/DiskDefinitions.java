package com.vmware.vcenter.vm.hardware;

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
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DiskDefinitions {
   public static final StructType backingInfo = backingInfoInit();
   public static final StructType backingSpec = backingSpecInit();
   public static final StructType vmdkCreateSpec = vmdkCreateSpecInit();
   public static final StructType info = infoInit();
   public static final StructType storagePolicySpec = storagePolicySpecInit();
   public static final StructType createSpec = createSpecInit();
   public static final StructType updateSpec = updateSpecInit();
   public static final StructType summary = summaryInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return DiskDefinitions.summary;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return DiskDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new IdType("com.vmware.vcenter.vm.hardware.Disk");
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final OperationDef __updateDef = __updateDefInit();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType backingInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm.hardware.disk.backing_type", DiskTypes.BackingType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vmdk_file", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vmdk_file", "vmdkFile", "getVmdkFile", "setVmdkFile");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("VMDK_FILE", Arrays.asList(new UnionValidator.FieldData("vmdk_file", false)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.disk.backing_info", fields, DiskTypes.BackingInfo.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType backingSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm.hardware.disk.backing_type", DiskTypes.BackingType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vmdk_file", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vmdk_file", "vmdkFile", "getVmdkFile", "setVmdkFile");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("VMDK_FILE", Arrays.asList(new UnionValidator.FieldData("vmdk_file", false)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.disk.backing_spec", fields, DiskTypes.BackingSpec.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType vmdkCreateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("capacity", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("capacity", "capacity", "getCapacity", "setCapacity");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_policy", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return DiskDefinitions.storagePolicySpec;
         }
      }));
      details = new StructType.FieldNameDetails("storage_policy", "storagePolicy", "getStoragePolicy", "setStoragePolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.disk.vmdk_create_spec", fields, DiskTypes.VmdkCreateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("label", new StringType());
      details = new StructType.FieldNameDetails("label", "label", "getLabel", "setLabel");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new EnumType("com.vmware.vcenter.vm.hardware.disk.host_bus_adapter_type", DiskTypes.HostBusAdapterType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ide", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ideAddressInfo;
         }
      }));
      details = new StructType.FieldNameDetails("ide", "ide", "getIde", "setIde");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("scsi", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.scsiAddressInfo;
         }
      }));
      details = new StructType.FieldNameDetails("scsi", "scsi", "getScsi", "setScsi");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sata", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sataAddressInfo;
         }
      }));
      details = new StructType.FieldNameDetails("sata", "sata", "getSata", "setSata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("backing", new TypeReference<StructType>() {
         public StructType resolve() {
            return DiskDefinitions.backingInfo;
         }
      });
      details = new StructType.FieldNameDetails("backing", "backing", "getBacking", "setBacking");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("capacity", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("capacity", "capacity", "getCapacity", "setCapacity");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("IDE", Arrays.asList(new UnionValidator.FieldData("ide", false)));
      caseFields.put("SCSI", Arrays.asList(new UnionValidator.FieldData("scsi", false)));
      caseFields.put("SATA", Arrays.asList(new UnionValidator.FieldData("sata", false)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.disk.info", fields, DiskTypes.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType storagePolicySpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("policy", new IdType("com.vmware.vcenter.StoragePolicy"));
      details = new StructType.FieldNameDetails("policy", "policy", "getPolicy", "setPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.disk.storage_policy_spec", fields, DiskTypes.StoragePolicySpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.disk.host_bus_adapter_type", DiskTypes.HostBusAdapterType.class)));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ide", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ideAddressSpec;
         }
      }));
      details = new StructType.FieldNameDetails("ide", "ide", "getIde", "setIde");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("scsi", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.scsiAddressSpec;
         }
      }));
      details = new StructType.FieldNameDetails("scsi", "scsi", "getScsi", "setScsi");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sata", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sataAddressSpec;
         }
      }));
      details = new StructType.FieldNameDetails("sata", "sata", "getSata", "setSata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("backing", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return DiskDefinitions.backingSpec;
         }
      }));
      details = new StructType.FieldNameDetails("backing", "backing", "getBacking", "setBacking");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("new_vmdk", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return DiskDefinitions.vmdkCreateSpec;
         }
      }));
      details = new StructType.FieldNameDetails("new_vmdk", "newVmdk", "getNewVmdk", "setNewVmdk");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("IDE", Arrays.asList(new UnionValidator.FieldData("ide", true)));
      caseFields.put("SCSI", Arrays.asList(new UnionValidator.FieldData("scsi", true)));
      caseFields.put("SATA", Arrays.asList(new UnionValidator.FieldData("sata", true)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.disk.create_spec", fields, DiskTypes.CreateSpec.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("backing", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return DiskDefinitions.backingSpec;
         }
      }));
      details = new StructType.FieldNameDetails("backing", "backing", "getBacking", "setBacking");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.disk.update_spec", fields, DiskTypes.UpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("disk", new IdType("com.vmware.vcenter.vm.hardware.Disk"));
      details = new StructType.FieldNameDetails("disk", "disk", "getDisk", "setDisk");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.disk.summary", fields, DiskTypes.Summary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/vcenter/vm/{vm}/hardware/disk", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("disk", new IdType("com.vmware.vcenter.vm.hardware.Disk"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/hardware/disk/{disk}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      operationDef.registerPathVariable("disk", "disk");
      return operationDef;
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return DiskDefinitions.createSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/vcenter/vm/{vm}/hardware/disk", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("disk", new IdType("com.vmware.vcenter.vm.hardware.Disk"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return DiskDefinitions.updateSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/vcenter/vm/{vm}/hardware/disk/{disk}", "PATCH", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      operationDef.registerPathVariable("disk", "disk");
      return operationDef;
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("disk", new IdType("com.vmware.vcenter.vm.hardware.Disk"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/vcenter/vm/{vm}/hardware/disk/{disk}", "DELETE", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      operationDef.registerPathVariable("disk", "disk");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef, __getDef, __createDef, __updateDef, __deleteDef);
   }
}

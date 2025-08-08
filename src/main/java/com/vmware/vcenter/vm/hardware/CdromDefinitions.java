package com.vmware.vcenter.vm.hardware;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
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

public class CdromDefinitions {
   public static final StructType backingInfo = backingInfoInit();
   public static final StructType backingSpec = backingSpecInit();
   public static final StructType info = infoInit();
   public static final StructType createSpec = createSpecInit();
   public static final StructType updateSpec = updateSpecInit();
   public static final StructType summary = summaryInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return CdromDefinitions.summary;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return CdromDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new IdType("com.vmware.vcenter.vm.hardware.Cdrom");
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final OperationDef __updateDef = __updateDefInit();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final StructType __connectInput = __connectInputInit();
   public static final Type __connectOutput = new VoidType();
   public static final OperationDef __connectDef = __connectDefInit();
   public static final StructType __disconnectInput = __disconnectInputInit();
   public static final Type __disconnectOutput = new VoidType();
   public static final OperationDef __disconnectDef = __disconnectDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType backingInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm.hardware.cdrom.backing_type", CdromTypes.BackingType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("iso_file", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("iso_file", "isoFile", "getIsoFile", "setIsoFile");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("host_device", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("host_device", "hostDevice", "getHostDevice", "setHostDevice");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("auto_detect", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("auto_detect", "autoDetect", "getAutoDetect", "setAutoDetect");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("device_access_type", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.cdrom.device_access_type", CdromTypes.DeviceAccessType.class)));
      details = new StructType.FieldNameDetails("device_access_type", "deviceAccessType", "getDeviceAccessType", "setDeviceAccessType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("ISO_FILE", Arrays.asList(new UnionValidator.FieldData("iso_file", false)));
      caseFields.put("HOST_DEVICE", Arrays.asList(new UnionValidator.FieldData("host_device", true), new UnionValidator.FieldData("auto_detect", false), new UnionValidator.FieldData("device_access_type", false)));
      caseFields.put("CLIENT_DEVICE", Arrays.asList(new UnionValidator.FieldData("device_access_type", false)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.cdrom.backing_info", fields, CdromTypes.BackingInfo.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType backingSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm.hardware.cdrom.backing_type", CdromTypes.BackingType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("iso_file", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("iso_file", "isoFile", "getIsoFile", "setIsoFile");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("host_device", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("host_device", "hostDevice", "getHostDevice", "setHostDevice");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("device_access_type", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.cdrom.device_access_type", CdromTypes.DeviceAccessType.class)));
      details = new StructType.FieldNameDetails("device_access_type", "deviceAccessType", "getDeviceAccessType", "setDeviceAccessType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("ISO_FILE", Arrays.asList(new UnionValidator.FieldData("iso_file", false)));
      caseFields.put("HOST_DEVICE", Arrays.asList(new UnionValidator.FieldData("host_device", true), new UnionValidator.FieldData("device_access_type", true)));
      caseFields.put("CLIENT_DEVICE", Arrays.asList(new UnionValidator.FieldData("device_access_type", true)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.cdrom.backing_spec", fields, CdromTypes.BackingSpec.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm.hardware.cdrom.host_bus_adapter_type", CdromTypes.HostBusAdapterType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("label", new StringType());
      details = new StructType.FieldNameDetails("label", "label", "getLabel", "setLabel");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ide", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ideAddressInfo;
         }
      }));
      details = new StructType.FieldNameDetails("ide", "ide", "getIde", "setIde");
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
            return CdromDefinitions.backingInfo;
         }
      });
      details = new StructType.FieldNameDetails("backing", "backing", "getBacking", "setBacking");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("state", new EnumType("com.vmware.vcenter.vm.hardware.connection_state", ConnectionState.class));
      details = new StructType.FieldNameDetails("state", "state", "getState", "setState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("start_connected", new BooleanType());
      details = new StructType.FieldNameDetails("start_connected", "startConnected", "getStartConnected", "setStartConnected");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("allow_guest_control", new BooleanType());
      details = new StructType.FieldNameDetails("allow_guest_control", "allowGuestControl", "getAllowGuestControl", "setAllowGuestControl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("IDE", Arrays.asList(new UnionValidator.FieldData("ide", false)));
      caseFields.put("SATA", Arrays.asList(new UnionValidator.FieldData("sata", false)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.cdrom.info", fields, CdromTypes.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.cdrom.host_bus_adapter_type", CdromTypes.HostBusAdapterType.class)));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ide", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ideAddressSpec;
         }
      }));
      details = new StructType.FieldNameDetails("ide", "ide", "getIde", "setIde");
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
            return CdromDefinitions.backingSpec;
         }
      }));
      details = new StructType.FieldNameDetails("backing", "backing", "getBacking", "setBacking");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("start_connected", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("start_connected", "startConnected", "getStartConnected", "setStartConnected");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("allow_guest_control", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("allow_guest_control", "allowGuestControl", "getAllowGuestControl", "setAllowGuestControl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("IDE", Arrays.asList(new UnionValidator.FieldData("ide", true)));
      caseFields.put("SATA", Arrays.asList(new UnionValidator.FieldData("sata", true)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.cdrom.create_spec", fields, CdromTypes.CreateSpec.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("backing", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return CdromDefinitions.backingSpec;
         }
      }));
      details = new StructType.FieldNameDetails("backing", "backing", "getBacking", "setBacking");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("start_connected", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("start_connected", "startConnected", "getStartConnected", "setStartConnected");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("allow_guest_control", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("allow_guest_control", "allowGuestControl", "getAllowGuestControl", "setAllowGuestControl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.cdrom.update_spec", fields, CdromTypes.UpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("cdrom", new IdType("com.vmware.vcenter.vm.hardware.Cdrom"));
      details = new StructType.FieldNameDetails("cdrom", "cdrom", "getCdrom", "setCdrom");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.cdrom.summary", fields, CdromTypes.Summary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/vcenter/vm/{vm}/hardware/cdrom", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("cdrom", new IdType("com.vmware.vcenter.vm.hardware.Cdrom"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/hardware/cdrom/{cdrom}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      operationDef.registerPathVariable("cdrom", "cdrom");
      return operationDef;
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return CdromDefinitions.createSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/vcenter/vm/{vm}/hardware/cdrom", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("cdrom", new IdType("com.vmware.vcenter.vm.hardware.Cdrom"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return CdromDefinitions.updateSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/vcenter/vm/{vm}/hardware/cdrom/{cdrom}", "PATCH", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      operationDef.registerPathVariable("cdrom", "cdrom");
      return operationDef;
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("cdrom", new IdType("com.vmware.vcenter.vm.hardware.Cdrom"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/vcenter/vm/{vm}/hardware/cdrom/{cdrom}", "DELETE", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      operationDef.registerPathVariable("cdrom", "cdrom");
      return operationDef;
   }

   private static StructType __connectInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("cdrom", new IdType("com.vmware.vcenter.vm.hardware.Cdrom"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __connectDefInit() {
      OperationDef operationDef = new OperationDef("connect", "/vcenter/vm/{vm}/hardware/cdrom/{cdrom}/connect", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      operationDef.registerPathVariable("cdrom", "cdrom");
      return operationDef;
   }

   private static StructType __disconnectInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("cdrom", new IdType("com.vmware.vcenter.vm.hardware.Cdrom"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __disconnectDefInit() {
      OperationDef operationDef = new OperationDef("disconnect", "/vcenter/vm/{vm}/hardware/cdrom/{cdrom}/disconnect", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      operationDef.registerPathVariable("cdrom", "cdrom");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef, __getDef, __createDef, __updateDef, __deleteDef, __connectDef, __disconnectDef);
   }
}

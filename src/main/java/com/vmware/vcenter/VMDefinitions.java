package com.vmware.vcenter;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SetType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vcenter.vm.GuestOS;
import com.vmware.vcenter.vm.HardwareDefinitions;
import com.vmware.vcenter.vm.HardwareTypes;
import com.vmware.vcenter.vm.PowerTypes;
import com.vmware.vcenter.vm.hardware.BootDefinitions;
import com.vmware.vcenter.vm.hardware.CdromDefinitions;
import com.vmware.vcenter.vm.hardware.CpuDefinitions;
import com.vmware.vcenter.vm.hardware.DiskDefinitions;
import com.vmware.vcenter.vm.hardware.EthernetDefinitions;
import com.vmware.vcenter.vm.hardware.FloppyDefinitions;
import com.vmware.vcenter.vm.hardware.MemoryDefinitions;
import com.vmware.vcenter.vm.hardware.ParallelDefinitions;
import com.vmware.vcenter.vm.hardware.SerialDefinitions;
import com.vmware.vcenter.vm.hardware.adapter.SataDefinitions;
import com.vmware.vcenter.vm.hardware.adapter.ScsiDefinitions;
import com.vmware.vcenter.vm.hardware.boot.DeviceDefinitions;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class VMDefinitions {
   public static final StructType placementSpec = placementSpecInit();
   public static final StructType storagePolicySpec = storagePolicySpecInit();
   public static final StructType createSpec = createSpecInit();
   public static final StructType info = infoInit();
   public static final StructType filterSpec = filterSpecInit();
   public static final StructType summary = summaryInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new IdType("VirtualMachine");
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return VMDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return VMDefinitions.summary;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType placementSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("folder", new OptionalType(new IdType("Folder")));
      details = new StructType.FieldNameDetails("folder", "folder", "getFolder", "setFolder");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("resource_pool", new OptionalType(new IdType("ResourcePool")));
      details = new StructType.FieldNameDetails("resource_pool", "resourcePool", "getResourcePool", "setResourcePool");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("host", new OptionalType(new IdType("HostSystem")));
      details = new StructType.FieldNameDetails("host", "host", "getHost", "setHost");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cluster", new OptionalType(new IdType("ClusterComputeResource")));
      details = new StructType.FieldNameDetails("cluster", "cluster", "getCluster", "setCluster");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("datastore", new OptionalType(new IdType("Datastore")));
      details = new StructType.FieldNameDetails("datastore", "datastore", "getDatastore", "setDatastore");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.VM.placement_spec", fields, VMTypes.PlacementSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType storagePolicySpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("policy", new IdType("com.vmware.vcenter.StoragePolicy"));
      details = new StructType.FieldNameDetails("policy", "policy", "getPolicy", "setPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.VM.storage_policy_spec", fields, VMTypes.StoragePolicySpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("guest_OS", new EnumType("com.vmware.vcenter.vm.guest_OS", GuestOS.class));
      details = new StructType.FieldNameDetails("guest_OS", "guestOS", "getGuestOS", "setGuestOS");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("placement", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return VMDefinitions.placementSpec;
         }
      }));
      details = new StructType.FieldNameDetails("placement", "placement", "getPlacement", "setPlacement");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hardware_version", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.version", HardwareTypes.Version.class)));
      details = new StructType.FieldNameDetails("hardware_version", "hardwareVersion", "getHardwareVersion", "setHardwareVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("boot", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return BootDefinitions.createSpec;
         }
      }));
      details = new StructType.FieldNameDetails("boot", "boot", "getBoot", "setBoot");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("boot_devices", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return DeviceDefinitions.entryCreateSpec;
         }
      })));
      details = new StructType.FieldNameDetails("boot_devices", "bootDevices", "getBootDevices", "setBootDevices");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cpu", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return CpuDefinitions.updateSpec;
         }
      }));
      details = new StructType.FieldNameDetails("cpu", "cpu", "getCpu", "setCpu");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("memory", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return MemoryDefinitions.updateSpec;
         }
      }));
      details = new StructType.FieldNameDetails("memory", "memory", "getMemory", "setMemory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disks", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return DiskDefinitions.createSpec;
         }
      })));
      details = new StructType.FieldNameDetails("disks", "disks", "getDisks", "setDisks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("nics", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return EthernetDefinitions.createSpec;
         }
      })));
      details = new StructType.FieldNameDetails("nics", "nics", "getNics", "setNics");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cdroms", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return CdromDefinitions.createSpec;
         }
      })));
      details = new StructType.FieldNameDetails("cdroms", "cdroms", "getCdroms", "setCdroms");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("floppies", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return FloppyDefinitions.createSpec;
         }
      })));
      details = new StructType.FieldNameDetails("floppies", "floppies", "getFloppies", "setFloppies");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("parallel_ports", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return ParallelDefinitions.createSpec;
         }
      })));
      details = new StructType.FieldNameDetails("parallel_ports", "parallelPorts", "getParallelPorts", "setParallelPorts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("serial_ports", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return SerialDefinitions.createSpec;
         }
      })));
      details = new StructType.FieldNameDetails("serial_ports", "serialPorts", "getSerialPorts", "setSerialPorts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sata_adapters", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return SataDefinitions.createSpec;
         }
      })));
      details = new StructType.FieldNameDetails("sata_adapters", "sataAdapters", "getSataAdapters", "setSataAdapters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("scsi_adapters", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return ScsiDefinitions.createSpec;
         }
      })));
      details = new StructType.FieldNameDetails("scsi_adapters", "scsiAdapters", "getScsiAdapters", "setScsiAdapters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_policy", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return VMDefinitions.storagePolicySpec;
         }
      }));
      details = new StructType.FieldNameDetails("storage_policy", "storagePolicy", "getStoragePolicy", "setStoragePolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.VM.create_spec", fields, VMTypes.CreateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("guest_OS", new EnumType("com.vmware.vcenter.vm.guest_OS", GuestOS.class));
      details = new StructType.FieldNameDetails("guest_OS", "guestOS", "getGuestOS", "setGuestOS");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("power_state", new EnumType("com.vmware.vcenter.vm.power.state", PowerTypes.State.class));
      details = new StructType.FieldNameDetails("power_state", "powerState", "getPowerState", "setPowerState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hardware", new TypeReference<StructType>() {
         public StructType resolve() {
            return HardwareDefinitions.info;
         }
      });
      details = new StructType.FieldNameDetails("hardware", "hardware", "getHardware", "setHardware");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("boot", new TypeReference<StructType>() {
         public StructType resolve() {
            return BootDefinitions.info;
         }
      });
      details = new StructType.FieldNameDetails("boot", "boot", "getBoot", "setBoot");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("boot_devices", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return DeviceDefinitions.entry;
         }
      }));
      details = new StructType.FieldNameDetails("boot_devices", "bootDevices", "getBootDevices", "setBootDevices");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cpu", new TypeReference<StructType>() {
         public StructType resolve() {
            return CpuDefinitions.info;
         }
      });
      details = new StructType.FieldNameDetails("cpu", "cpu", "getCpu", "setCpu");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("memory", new TypeReference<StructType>() {
         public StructType resolve() {
            return MemoryDefinitions.info;
         }
      });
      details = new StructType.FieldNameDetails("memory", "memory", "getMemory", "setMemory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disks", new MapType(new IdType("com.vmware.vcenter.vm.hardware.Disk"), new TypeReference<StructType>() {
         public StructType resolve() {
            return DiskDefinitions.info;
         }
      }));
      details = new StructType.FieldNameDetails("disks", "disks", "getDisks", "setDisks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("nics", new MapType(new IdType("com.vmware.vcenter.vm.hardware.Ethernet"), new TypeReference<StructType>() {
         public StructType resolve() {
            return EthernetDefinitions.info;
         }
      }));
      details = new StructType.FieldNameDetails("nics", "nics", "getNics", "setNics");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cdroms", new MapType(new IdType("com.vmware.vcenter.vm.hardware.Cdrom"), new TypeReference<StructType>() {
         public StructType resolve() {
            return CdromDefinitions.info;
         }
      }));
      details = new StructType.FieldNameDetails("cdroms", "cdroms", "getCdroms", "setCdroms");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("floppies", new MapType(new IdType("com.vmware.vcenter.vm.hardware.Floppy"), new TypeReference<StructType>() {
         public StructType resolve() {
            return FloppyDefinitions.info;
         }
      }));
      details = new StructType.FieldNameDetails("floppies", "floppies", "getFloppies", "setFloppies");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("parallel_ports", new MapType(new IdType("com.vmware.vcenter.vm.hardware.ParallelPort"), new TypeReference<StructType>() {
         public StructType resolve() {
            return ParallelDefinitions.info;
         }
      }));
      details = new StructType.FieldNameDetails("parallel_ports", "parallelPorts", "getParallelPorts", "setParallelPorts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("serial_ports", new MapType(new IdType("com.vmware.vcenter.vm.hardware.SerialPort"), new TypeReference<StructType>() {
         public StructType resolve() {
            return SerialDefinitions.info;
         }
      }));
      details = new StructType.FieldNameDetails("serial_ports", "serialPorts", "getSerialPorts", "setSerialPorts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sata_adapters", new MapType(new IdType("com.vmware.vcenter.vm.hardware.SataAdapter"), new TypeReference<StructType>() {
         public StructType resolve() {
            return SataDefinitions.info;
         }
      }));
      details = new StructType.FieldNameDetails("sata_adapters", "sataAdapters", "getSataAdapters", "setSataAdapters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("scsi_adapters", new MapType(new IdType("com.vmware.vcenter.vm.hardware.ScsiAdapter"), new TypeReference<StructType>() {
         public StructType resolve() {
            return ScsiDefinitions.info;
         }
      }));
      details = new StructType.FieldNameDetails("scsi_adapters", "scsiAdapters", "getScsiAdapters", "setScsiAdapters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.VM.info", fields, VMTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType filterSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vms", new OptionalType(new SetType(new IdType("VirtualMachine"))));
      details = new StructType.FieldNameDetails("vms", "vms", "getVms", "setVms");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("names", new OptionalType(new SetType(new StringType())));
      details = new StructType.FieldNameDetails("names", "names", "getNames", "setNames");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("folders", new OptionalType(new SetType(new IdType("Folder"))));
      details = new StructType.FieldNameDetails("folders", "folders", "getFolders", "setFolders");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("datacenters", new OptionalType(new SetType(new IdType("Datacenter"))));
      details = new StructType.FieldNameDetails("datacenters", "datacenters", "getDatacenters", "setDatacenters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hosts", new OptionalType(new SetType(new IdType("HostSystem"))));
      details = new StructType.FieldNameDetails("hosts", "hosts", "getHosts", "setHosts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("clusters", new OptionalType(new SetType(new IdType("ClusterComputeResource"))));
      details = new StructType.FieldNameDetails("clusters", "clusters", "getClusters", "setClusters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("resource_pools", new OptionalType(new SetType(new IdType("ResourcePool"))));
      details = new StructType.FieldNameDetails("resource_pools", "resourcePools", "getResourcePools", "setResourcePools");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("power_states", new OptionalType(new SetType(new EnumType("com.vmware.vcenter.vm.power.state", PowerTypes.State.class))));
      details = new StructType.FieldNameDetails("power_states", "powerStates", "getPowerStates", "setPowerStates");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.VM.filter_spec", fields, VMTypes.FilterSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      details = new StructType.FieldNameDetails("vm", "vm", "getVm", "setVm");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("power_state", new EnumType("com.vmware.vcenter.vm.power.state", PowerTypes.State.class));
      details = new StructType.FieldNameDetails("power_state", "powerState", "getPowerState", "setPowerState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cpu_count", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("cpu_count", "cpuCount", "getCpuCount", "setCpuCount");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("memory_size_MiB", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("memory_size_MiB", "memorySizeMiB", "getMemorySizeMiB", "setMemorySizeMiB");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.VM.summary", fields, VMTypes.Summary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return VMDefinitions.createSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/vcenter/vm", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/vcenter/vm/{vm}", "DELETE", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("filter", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return VMDefinitions.filterSpec;
         }
      }));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/vcenter/vm", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__createDef, __getDef, __deleteDef, __listDef);
   }
}

package com.vmware.vcenter.vm_template;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SetType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import com.vmware.vcenter.vm.GuestOS;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LibraryItemsDefinitions {
   public static final StructType createSpec = createSpecInit();
   public static final StructType createPlacementSpec = createPlacementSpecInit();
   public static final StructType createSpecVmHomeStoragePolicy = createSpecVmHomeStoragePolicyInit();
   public static final StructType createSpecVmHomeStorage = createSpecVmHomeStorageInit();
   public static final StructType createSpecDiskStoragePolicy = createSpecDiskStoragePolicyInit();
   public static final StructType createSpecDiskStorage = createSpecDiskStorageInit();
   public static final StructType deploySpec = deploySpecInit();
   public static final StructType hardwareCustomizationSpec = hardwareCustomizationSpecInit();
   public static final StructType diskUpdateSpec = diskUpdateSpecInit();
   public static final StructType cpuUpdateSpec = cpuUpdateSpecInit();
   public static final StructType memoryUpdateSpec = memoryUpdateSpecInit();
   public static final StructType ethernetUpdateSpec = ethernetUpdateSpecInit();
   public static final StructType deployPlacementSpec = deployPlacementSpecInit();
   public static final StructType deploySpecVmHomeStoragePolicy = deploySpecVmHomeStoragePolicyInit();
   public static final StructType deploySpecVmHomeStorage = deploySpecVmHomeStorageInit();
   public static final StructType deploySpecDiskStoragePolicy = deploySpecDiskStoragePolicyInit();
   public static final StructType deploySpecDiskStorage = deploySpecDiskStorageInit();
   public static final StructType guestCustomizationSpec = guestCustomizationSpecInit();
   public static final StructType info = infoInit();
   public static final StructType cpuInfo = cpuInfoInit();
   public static final StructType memoryInfo = memoryInfoInit();
   public static final StructType vmHomeStorageInfo = vmHomeStorageInfoInit();
   public static final StructType diskInfo = diskInfoInit();
   public static final StructType diskStorageInfo = diskStorageInfoInit();
   public static final StructType ethernetInfo = ethernetInfoInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new IdType("com.vmware.content.library.Item");
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __deployInput = __deployInputInit();
   public static final Type __deployOutput = new IdType("VirtualMachine");
   public static final OperationDef __deployDef = __deployDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new OptionalType(new TypeReference<StructType>() {
      public StructType resolve() {
         return LibraryItemsDefinitions.info;
      }
   });
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType createSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("source_vm", new IdType("VirtualMachine"));
      details = new StructType.FieldNameDetails("source_vm", "sourceVm", "getSourceVm", "setSourceVm");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("library", new IdType("com.vmware.content.Library"));
      details = new StructType.FieldNameDetails("library", "library", "getLibrary", "setLibrary");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vm_home_storage", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.createSpecVmHomeStorage;
         }
      }));
      details = new StructType.FieldNameDetails("vm_home_storage", "vmHomeStorage", "getVmHomeStorage", "setVmHomeStorage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disk_storage", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.createSpecDiskStorage;
         }
      }));
      details = new StructType.FieldNameDetails("disk_storage", "diskStorage", "getDiskStorage", "setDiskStorage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disk_storage_overrides", new OptionalType(new MapType(new IdType("com.vmware.vcenter.vm.hardware.Disk"), new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.createSpecDiskStorage;
         }
      })));
      details = new StructType.FieldNameDetails("disk_storage_overrides", "diskStorageOverrides", "getDiskStorageOverrides", "setDiskStorageOverrides");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("placement", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.createPlacementSpec;
         }
      }));
      details = new StructType.FieldNameDetails("placement", "placement", "getPlacement", "setPlacement");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.create_spec", fields, LibraryItemsTypes.CreateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createPlacementSpecInit() {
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
      return new StructType("com.vmware.vcenter.vm_template.library_items.create_placement_spec", fields, LibraryItemsTypes.CreatePlacementSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createSpecVmHomeStoragePolicyInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm_template.library_items.create_spec_vm_home_storage_policy.type", LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("policy", new OptionalType(new IdType("com.vmware.spbm.StorageProfile")));
      details = new StructType.FieldNameDetails("policy", "policy", "getPolicy", "setPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("USE_SPECIFIED_POLICY", Arrays.asList(new UnionValidator.FieldData("policy", false)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm_template.library_items.create_spec_vm_home_storage_policy", fields, LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createSpecVmHomeStorageInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("datastore", new OptionalType(new IdType("Datastore")));
      details = new StructType.FieldNameDetails("datastore", "datastore", "getDatastore", "setDatastore");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_policy", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.createSpecVmHomeStoragePolicy;
         }
      }));
      details = new StructType.FieldNameDetails("storage_policy", "storagePolicy", "getStoragePolicy", "setStoragePolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.create_spec_vm_home_storage", fields, LibraryItemsTypes.CreateSpecVmHomeStorage.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createSpecDiskStoragePolicyInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm_template.library_items.create_spec_disk_storage_policy.type", LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("policy", new OptionalType(new IdType("com.vmware.spbm.StorageProfile")));
      details = new StructType.FieldNameDetails("policy", "policy", "getPolicy", "setPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("USE_SPECIFIED_POLICY", Arrays.asList(new UnionValidator.FieldData("policy", false)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm_template.library_items.create_spec_disk_storage_policy", fields, LibraryItemsTypes.CreateSpecDiskStoragePolicy.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createSpecDiskStorageInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("datastore", new OptionalType(new IdType("Datastore")));
      details = new StructType.FieldNameDetails("datastore", "datastore", "getDatastore", "setDatastore");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_policy", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.createSpecDiskStoragePolicy;
         }
      }));
      details = new StructType.FieldNameDetails("storage_policy", "storagePolicy", "getStoragePolicy", "setStoragePolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.create_spec_disk_storage", fields, LibraryItemsTypes.CreateSpecDiskStorage.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType deploySpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vm_home_storage", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.deploySpecVmHomeStorage;
         }
      }));
      details = new StructType.FieldNameDetails("vm_home_storage", "vmHomeStorage", "getVmHomeStorage", "setVmHomeStorage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disk_storage", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.deploySpecDiskStorage;
         }
      }));
      details = new StructType.FieldNameDetails("disk_storage", "diskStorage", "getDiskStorage", "setDiskStorage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disk_storage_overrides", new OptionalType(new MapType(new IdType("com.vmware.vcenter.vm.hardware.Disk"), new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.deploySpecDiskStorage;
         }
      })));
      details = new StructType.FieldNameDetails("disk_storage_overrides", "diskStorageOverrides", "getDiskStorageOverrides", "setDiskStorageOverrides");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("placement", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.deployPlacementSpec;
         }
      }));
      details = new StructType.FieldNameDetails("placement", "placement", "getPlacement", "setPlacement");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("powered_on", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("powered_on", "poweredOn", "getPoweredOn", "setPoweredOn");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("guest_customization", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.guestCustomizationSpec;
         }
      }));
      details = new StructType.FieldNameDetails("guest_customization", "guestCustomization", "getGuestCustomization", "setGuestCustomization");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hardware_customization", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.hardwareCustomizationSpec;
         }
      }));
      details = new StructType.FieldNameDetails("hardware_customization", "hardwareCustomization", "getHardwareCustomization", "setHardwareCustomization");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.deploy_spec", fields, LibraryItemsTypes.DeploySpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType hardwareCustomizationSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("nics", new OptionalType(new MapType(new IdType("com.vmware.vcenter.vm.hardware.Ethernet"), new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.ethernetUpdateSpec;
         }
      })));
      details = new StructType.FieldNameDetails("nics", "nics", "getNics", "setNics");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disks_to_remove", new OptionalType(new SetType(new IdType("com.vmware.vcenter.vm.hardware.Disk"))));
      details = new StructType.FieldNameDetails("disks_to_remove", "disksToRemove", "getDisksToRemove", "setDisksToRemove");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disks_to_update", new OptionalType(new MapType(new IdType("com.vmware.vcenter.vm.hardware.Disk"), new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.diskUpdateSpec;
         }
      })));
      details = new StructType.FieldNameDetails("disks_to_update", "disksToUpdate", "getDisksToUpdate", "setDisksToUpdate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cpu_update", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.cpuUpdateSpec;
         }
      }));
      details = new StructType.FieldNameDetails("cpu_update", "cpuUpdate", "getCpuUpdate", "setCpuUpdate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("memory_update", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.memoryUpdateSpec;
         }
      }));
      details = new StructType.FieldNameDetails("memory_update", "memoryUpdate", "getMemoryUpdate", "setMemoryUpdate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.hardware_customization_spec", fields, LibraryItemsTypes.HardwareCustomizationSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType diskUpdateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("capacity", new IntegerType());
      details = new StructType.FieldNameDetails("capacity", "capacity", "getCapacity", "setCapacity");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.disk_update_spec", fields, LibraryItemsTypes.DiskUpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType cpuUpdateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("num_cpus", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("num_cpus", "numCpus", "getNumCpus", "setNumCpus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("num_cores_per_socket", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("num_cores_per_socket", "numCoresPerSocket", "getNumCoresPerSocket", "setNumCoresPerSocket");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.cpu_update_spec", fields, LibraryItemsTypes.CpuUpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType memoryUpdateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("memory", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("memory", "memory", "getMemory", "setMemory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.memory_update_spec", fields, LibraryItemsTypes.MemoryUpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ethernetUpdateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("network", new OptionalType(new IdType("Network")));
      details = new StructType.FieldNameDetails("network", "network", "getNetwork", "setNetwork");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.ethernet_update_spec", fields, LibraryItemsTypes.EthernetUpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType deployPlacementSpecInit() {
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
      return new StructType("com.vmware.vcenter.vm_template.library_items.deploy_placement_spec", fields, LibraryItemsTypes.DeployPlacementSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType deploySpecVmHomeStoragePolicyInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm_template.library_items.deploy_spec_vm_home_storage_policy.type", LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("policy", new OptionalType(new IdType("com.vmware.spbm.StorageProfile")));
      details = new StructType.FieldNameDetails("policy", "policy", "getPolicy", "setPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("USE_SPECIFIED_POLICY", Arrays.asList(new UnionValidator.FieldData("policy", false)));
      caseFields.put("USE_SOURCE_POLICY", Arrays.asList());
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm_template.library_items.deploy_spec_vm_home_storage_policy", fields, LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType deploySpecVmHomeStorageInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("datastore", new OptionalType(new IdType("Datastore")));
      details = new StructType.FieldNameDetails("datastore", "datastore", "getDatastore", "setDatastore");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_policy", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.deploySpecVmHomeStoragePolicy;
         }
      }));
      details = new StructType.FieldNameDetails("storage_policy", "storagePolicy", "getStoragePolicy", "setStoragePolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.deploy_spec_vm_home_storage", fields, LibraryItemsTypes.DeploySpecVmHomeStorage.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType deploySpecDiskStoragePolicyInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm_template.library_items.deploy_spec_disk_storage_policy.type", LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("policy", new OptionalType(new IdType("com.vmware.spbm.StorageProfile")));
      details = new StructType.FieldNameDetails("policy", "policy", "getPolicy", "setPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("USE_SPECIFIED_POLICY", Arrays.asList(new UnionValidator.FieldData("policy", false)));
      caseFields.put("USE_SOURCE_POLICY", Arrays.asList());
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm_template.library_items.deploy_spec_disk_storage_policy", fields, LibraryItemsTypes.DeploySpecDiskStoragePolicy.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType deploySpecDiskStorageInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("datastore", new OptionalType(new IdType("Datastore")));
      details = new StructType.FieldNameDetails("datastore", "datastore", "getDatastore", "setDatastore");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_policy", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.deploySpecDiskStoragePolicy;
         }
      }));
      details = new StructType.FieldNameDetails("storage_policy", "storagePolicy", "getStoragePolicy", "setStoragePolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.deploy_spec_disk_storage", fields, LibraryItemsTypes.DeploySpecDiskStorage.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType guestCustomizationSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.guest_customization_spec", fields, LibraryItemsTypes.GuestCustomizationSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("guest_OS", new EnumType("com.vmware.vcenter.vm.guest_OS", GuestOS.class));
      details = new StructType.FieldNameDetails("guest_OS", "guestOS", "getGuestOS", "setGuestOS");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cpu", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.cpuInfo;
         }
      });
      details = new StructType.FieldNameDetails("cpu", "cpu", "getCpu", "setCpu");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("memory", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.memoryInfo;
         }
      });
      details = new StructType.FieldNameDetails("memory", "memory", "getMemory", "setMemory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vm_home_storage", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.vmHomeStorageInfo;
         }
      });
      details = new StructType.FieldNameDetails("vm_home_storage", "vmHomeStorage", "getVmHomeStorage", "setVmHomeStorage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disks", new MapType(new IdType("com.vmware.vcenter.vm.hardware.Disk"), new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.diskInfo;
         }
      }));
      details = new StructType.FieldNameDetails("disks", "disks", "getDisks", "setDisks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("nics", new MapType(new IdType("com.vmware.vcenter.vm.hardware.Ethernet"), new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.ethernetInfo;
         }
      }));
      details = new StructType.FieldNameDetails("nics", "nics", "getNics", "setNics");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vm_template", new OptionalType(new IdType("VirtualMachine")));
      details = new StructType.FieldNameDetails("vm_template", "vmTemplate", "getVmTemplate", "setVmTemplate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.info", fields, LibraryItemsTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType cpuInfoInit() {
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
      return new StructType("com.vmware.vcenter.vm_template.library_items.cpu_info", fields, LibraryItemsTypes.CpuInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType memoryInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("size_MiB", new IntegerType());
      details = new StructType.FieldNameDetails("size_MiB", "sizeMiB", "getSizeMiB", "setSizeMiB");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.memory_info", fields, LibraryItemsTypes.MemoryInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType vmHomeStorageInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("datastore", new IdType("Datastore"));
      details = new StructType.FieldNameDetails("datastore", "datastore", "getDatastore", "setDatastore");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_policy", new OptionalType(new IdType("com.vmware.spbm.StorageProfile")));
      details = new StructType.FieldNameDetails("storage_policy", "storagePolicy", "getStoragePolicy", "setStoragePolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.vm_home_storage_info", fields, LibraryItemsTypes.VmHomeStorageInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType diskInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("capacity", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("capacity", "capacity", "getCapacity", "setCapacity");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disk_storage", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.diskStorageInfo;
         }
      });
      details = new StructType.FieldNameDetails("disk_storage", "diskStorage", "getDiskStorage", "setDiskStorage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.disk_info", fields, LibraryItemsTypes.DiskInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType diskStorageInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("datastore", new IdType("Datastore"));
      details = new StructType.FieldNameDetails("datastore", "datastore", "getDatastore", "setDatastore");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_policy", new OptionalType(new IdType("com.vmware.spbm.StorageProfile")));
      details = new StructType.FieldNameDetails("storage_policy", "storagePolicy", "getStoragePolicy", "setStoragePolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.disk_storage_info", fields, LibraryItemsTypes.DiskStorageInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ethernetInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("backing_type", new EnumType("com.vmware.vcenter.vm_template.library_items.ethernet_info.network_backing_type", LibraryItemsTypes.EthernetInfo.NetworkBackingType.class));
      details = new StructType.FieldNameDetails("backing_type", "backingType", "getBackingType", "setBackingType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("mac_type", new EnumType("com.vmware.vcenter.vm_template.library_items.ethernet_info.mac_address_type", LibraryItemsTypes.EthernetInfo.MacAddressType.class));
      details = new StructType.FieldNameDetails("mac_type", "macType", "getMacType", "setMacType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("network", new OptionalType(new IdType("Network")));
      details = new StructType.FieldNameDetails("network", "network", "getNetwork", "setNetwork");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm_template.library_items.ethernet_info", fields, LibraryItemsTypes.EthernetInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.createSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/vcenter/vm-template/library-items", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __deployInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("template_library_item", new IdType("com.vmware.content.library.Item"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemsDefinitions.deploySpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deployDefInit() {
      OperationDef operationDef = new OperationDef("deploy", "/vcenter/vm-template/library-items/{item}", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("item", "template_library_item");
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("template_library_item", new IdType("com.vmware.content.library.Item"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm-template/library-items/{item}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("item", "template_library_item");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__createDef, __deployDef, __getDef);
   }
}

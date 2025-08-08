package com.vmware.vcenter.ovf;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DynamicStructType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.HasFieldsOfValidator;
import com.vmware.vapi.internal.bindings.IsOneOfValidator;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LibraryItemDefinitions {
   public static final StructType deployableIdentity = deployableIdentityInit();
   public static final StructType resourcePoolDeploymentSpec = resourcePoolDeploymentSpecInit();
   public static final StructType storageGroupMapping = storageGroupMappingInit();
   public static final StructType resultInfo = resultInfoInit();
   public static final StructType deploymentResult = deploymentResultInit();
   public static final StructType deploymentTarget = deploymentTargetInit();
   public static final StructType ovfSummary = ovfSummaryInit();
   public static final StructType createTarget = createTargetInit();
   public static final StructType createSpec = createSpecInit();
   public static final StructType createResult = createResultInit();
   public static final StructType __deployInput = __deployInputInit();
   public static final Type __deployOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return LibraryItemDefinitions.deploymentResult;
      }
   };
   public static final StructType __filterInput = __filterInputInit();
   public static final Type __filterOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return LibraryItemDefinitions.ovfSummary;
      }
   };
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return LibraryItemDefinitions.createResult;
      }
   };

   private static StructType deployableIdentityInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new StringType());
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new IdType((String[])null, "type"));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      validators.add(new IsOneOfValidator("type", new String[]{"VirtualMachine", "VirtualApp"}));
      return new StructType("com.vmware.vcenter.ovf.library_item.deployable_identity", fields, LibraryItemTypes.DeployableIdentity.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType resourcePoolDeploymentSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("annotation", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("annotation", "annotation", "getAnnotation", "setAnnotation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("accept_all_EULA", new BooleanType());
      details = new StructType.FieldNameDetails("accept_all_EULA", "acceptAllEULA", "getAcceptAllEULA", "setAcceptAllEULA");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("network_mappings", new OptionalType(new MapType(new StringType(), new IdType("Network"))));
      details = new StructType.FieldNameDetails("network_mappings", "networkMappings", "getNetworkMappings", "setNetworkMappings");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_mappings", new OptionalType(new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemDefinitions.storageGroupMapping;
         }
      })));
      details = new StructType.FieldNameDetails("storage_mappings", "storageMappings", "getStorageMappings", "setStorageMappings");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_provisioning", new OptionalType(new EnumType("com.vmware.vcenter.ovf.disk_provisioning_type", DiskProvisioningType.class)));
      details = new StructType.FieldNameDetails("storage_provisioning", "storageProvisioning", "getStorageProvisioning", "setStorageProvisioning");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_profile_id", new OptionalType(new IdType("StorageProfile")));
      details = new StructType.FieldNameDetails("storage_profile_id", "storageProfileId", "getStorageProfileId", "setStorageProfileId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("locale", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("locale", "locale", "getLocale", "setLocale");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("flags", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("flags", "flags", "getFlags", "setFlags");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("additional_parameters", new OptionalType(new ListType(new DynamicStructType(Arrays.asList(new HasFieldsOfValidator(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ovfParams;
         }
      }))))));
      details = new StructType.FieldNameDetails("additional_parameters", "additionalParameters", "getAdditionalParameters", "setAdditionalParameters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_datastore_id", new OptionalType(new IdType("Datastore")));
      details = new StructType.FieldNameDetails("default_datastore_id", "defaultDatastoreId", "getDefaultDatastoreId", "setDefaultDatastoreId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.library_item.resource_pool_deployment_spec", fields, LibraryItemTypes.ResourcePoolDeploymentSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType storageGroupMappingInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.ovf.library_item.storage_group_mapping.type", LibraryItemTypes.StorageGroupMapping.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("datastore_id", new OptionalType(new IdType("Datastore")));
      details = new StructType.FieldNameDetails("datastore_id", "datastoreId", "getDatastoreId", "setDatastoreId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_profile_id", new OptionalType(new IdType("StorageProfile")));
      details = new StructType.FieldNameDetails("storage_profile_id", "storageProfileId", "getStorageProfileId", "setStorageProfileId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("provisioning", new OptionalType(new EnumType("com.vmware.vcenter.ovf.disk_provisioning_type", DiskProvisioningType.class)));
      details = new StructType.FieldNameDetails("provisioning", "provisioning", "getProvisioning", "setProvisioning");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("DATASTORE", Arrays.asList(new UnionValidator.FieldData("datastore_id", false)));
      caseFields.put("STORAGE_PROFILE", Arrays.asList(new UnionValidator.FieldData("storage_profile_id", false)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.ovf.library_item.storage_group_mapping", fields, LibraryItemTypes.StorageGroupMapping.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType resultInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("errors", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ovfError;
         }
      }));
      details = new StructType.FieldNameDetails("errors", "errors", "getErrors", "setErrors");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("warnings", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ovfWarning;
         }
      }));
      details = new StructType.FieldNameDetails("warnings", "warnings", "getWarnings", "setWarnings");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("information", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ovfInfo;
         }
      }));
      details = new StructType.FieldNameDetails("information", "information", "getInformation", "setInformation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.library_item.result_info", fields, LibraryItemTypes.ResultInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType deploymentResultInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("succeeded", new BooleanType());
      details = new StructType.FieldNameDetails("succeeded", "succeeded", "getSucceeded", "setSucceeded");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("resource_id", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemDefinitions.deployableIdentity;
         }
      }));
      details = new StructType.FieldNameDetails("resource_id", "resourceId", "getResourceId", "setResourceId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemDefinitions.resultInfo;
         }
      }));
      details = new StructType.FieldNameDetails("error", "error", "getError", "setError");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.library_item.deployment_result", fields, LibraryItemTypes.DeploymentResult.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType deploymentTargetInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("resource_pool_id", new IdType("ResourcePool"));
      details = new StructType.FieldNameDetails("resource_pool_id", "resourcePoolId", "getResourcePoolId", "setResourcePoolId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("host_id", new OptionalType(new IdType("HostSystem")));
      details = new StructType.FieldNameDetails("host_id", "hostId", "getHostId", "setHostId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("folder_id", new OptionalType(new IdType("Folder")));
      details = new StructType.FieldNameDetails("folder_id", "folderId", "getFolderId", "setFolderId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.library_item.deployment_target", fields, LibraryItemTypes.DeploymentTarget.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ovfSummaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("annotation", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("annotation", "annotation", "getAnnotation", "setAnnotation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("EULAs", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("EULAs", "eULAs", "getEULAs", "setEULAs");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("networks", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("networks", "networks", "getNetworks", "setNetworks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_groups", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("storage_groups", "storageGroups", "getStorageGroups", "setStorageGroups");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("additional_params", new OptionalType(new ListType(new DynamicStructType(Arrays.asList(new HasFieldsOfValidator(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ovfParams;
         }
      }))))));
      details = new StructType.FieldNameDetails("additional_params", "additionalParams", "getAdditionalParams", "setAdditionalParams");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.library_item.ovf_summary", fields, LibraryItemTypes.OvfSummary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createTargetInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("library_id", new OptionalType(new IdType("com.vmware.content.Library")));
      details = new StructType.FieldNameDetails("library_id", "libraryId", "getLibraryId", "setLibraryId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("library_item_id", new OptionalType(new IdType("com.vmware.content.library.Item")));
      details = new StructType.FieldNameDetails("library_item_id", "libraryItemId", "getLibraryItemId", "setLibraryItemId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.library_item.create_target", fields, LibraryItemTypes.CreateTarget.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("flags", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("flags", "flags", "getFlags", "setFlags");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.library_item.create_spec", fields, LibraryItemTypes.CreateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createResultInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("succeeded", new BooleanType());
      details = new StructType.FieldNameDetails("succeeded", "succeeded", "getSucceeded", "setSucceeded");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ovf_library_item_id", new OptionalType(new IdType("com.vmware.content.library.Item")));
      details = new StructType.FieldNameDetails("ovf_library_item_id", "ovfLibraryItemId", "getOvfLibraryItemId", "setOvfLibraryItemId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemDefinitions.resultInfo;
         }
      }));
      details = new StructType.FieldNameDetails("error", "error", "getError", "setError");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.library_item.create_result", fields, LibraryItemTypes.CreateResult.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __deployInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("client_token", new OptionalType(new StringType()));
      fields.put("ovf_library_item_id", new IdType("com.vmware.content.library.Item"));
      fields.put("target", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemDefinitions.deploymentTarget;
         }
      });
      fields.put("deployment_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemDefinitions.resourcePoolDeploymentSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __filterInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("ovf_library_item_id", new IdType("com.vmware.content.library.Item"));
      fields.put("target", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemDefinitions.deploymentTarget;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("client_token", new OptionalType(new StringType()));
      fields.put("source", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemDefinitions.deployableIdentity;
         }
      });
      fields.put("target", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemDefinitions.createTarget;
         }
      });
      fields.put("create_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryItemDefinitions.createSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}

package com.vmware.content;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType configurationModel = configurationModelInit();
   public static final StructType libraryModel = libraryModelInit();

   private static StructType configurationModelInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("automatic_sync_enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("automatic_sync_enabled", "automaticSyncEnabled", "getAutomaticSyncEnabled", "setAutomaticSyncEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("automatic_sync_start_hour", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("automatic_sync_start_hour", "automaticSyncStartHour", "getAutomaticSyncStartHour", "setAutomaticSyncStartHour");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("automatic_sync_stop_hour", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("automatic_sync_stop_hour", "automaticSyncStopHour", "getAutomaticSyncStopHour", "setAutomaticSyncStopHour");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("maximum_concurrent_item_syncs", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("maximum_concurrent_item_syncs", "maximumConcurrentItemSyncs", "getMaximumConcurrentItemSyncs", "setMaximumConcurrentItemSyncs");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.configuration_model", fields, ConfigurationModel.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType libraryModelInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new OptionalType(new IdType("com.vmware.content.Library")));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("creation_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("creation_time", "creationTime", "getCreationTime", "setCreationTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("last_modified_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("last_modified_time", "lastModifiedTime", "getLastModifiedTime", "setLastModifiedTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("last_sync_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("last_sync_time", "lastSyncTime", "getLastSyncTime", "setLastSyncTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_backings", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.StructDefinitions.storageBacking;
         }
      })));
      details = new StructType.FieldNameDetails("storage_backings", "storageBackings", "getStorageBackings", "setStorageBackings");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new EnumType("com.vmware.content.library_model.library_type", LibraryModel.LibraryType.class)));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("optimization_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.StructDefinitions.optimizationInfo;
         }
      }));
      details = new StructType.FieldNameDetails("optimization_info", "optimizationInfo", "getOptimizationInfo", "setOptimizationInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("publish_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.StructDefinitions.publishInfo;
         }
      }));
      details = new StructType.FieldNameDetails("publish_info", "publishInfo", "getPublishInfo", "setPublishInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("subscription_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.StructDefinitions.subscriptionInfo;
         }
      }));
      details = new StructType.FieldNameDetails("subscription_info", "subscriptionInfo", "getSubscriptionInfo", "setSubscriptionInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("server_guid", new OptionalType(new IdType("com.vmware.vcenter.VCenter")));
      details = new StructType.FieldNameDetails("server_guid", "serverGuid", "getServerGuid", "setServerGuid");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library_model", fields, LibraryModel.class, (List)validators, true, Arrays.asList("id"), fieldNameDetails);
   }
}

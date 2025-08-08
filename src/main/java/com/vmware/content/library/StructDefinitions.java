package com.vmware.content.library;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SecretType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.UriType;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType itemModel = itemModelInit();
   public static final StructType optimizationInfo = optimizationInfoInit();
   public static final StructType publishInfo = publishInfoInit();
   public static final StructType storageBacking = storageBackingInit();
   public static final StructType subscriptionInfo = subscriptionInfoInit();

   private static StructType itemModelInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new OptionalType(new IdType("com.vmware.content.library.Item")));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("library_id", new OptionalType(new IdType("com.vmware.content.Library")));
      details = new StructType.FieldNameDetails("library_id", "libraryId", "getLibraryId", "setLibraryId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("content_version", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("content_version", "contentVersion", "getContentVersion", "setContentVersion");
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
      fields.put("metadata_version", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("metadata_version", "metadataVersion", "getMetadataVersion", "setMetadataVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cached", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("cached", "cached", "getCached", "setCached");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("size", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("size", "size", "getSize", "setSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("source_id", new OptionalType(new IdType("com.vmware.content.library.Item")));
      details = new StructType.FieldNameDetails("source_id", "sourceId", "getSourceId", "setSourceId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.item_model", fields, ItemModel.class, (List)validators, true, Arrays.asList("id"), fieldNameDetails);
   }

   private static StructType optimizationInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("optimize_remote_publishing", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("optimize_remote_publishing", "optimizeRemotePublishing", "getOptimizeRemotePublishing", "setOptimizeRemotePublishing");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.optimization_info", fields, OptimizationInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType publishInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("authentication_method", new OptionalType(new EnumType("com.vmware.content.library.publish_info.authentication_method", PublishInfo.AuthenticationMethod.class)));
      details = new StructType.FieldNameDetails("authentication_method", "authenticationMethod", "getAuthenticationMethod", "setAuthenticationMethod");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("published", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("published", "published", "getPublished", "setPublished");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("publish_url", new OptionalType(new UriType()));
      details = new StructType.FieldNameDetails("publish_url", "publishUrl", "getPublishUrl", "setPublishUrl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("user_name", "userName", "getUserName", "setUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("password", "password", "getPassword", "setPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("current_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("current_password", "currentPassword", "getCurrentPassword", "setCurrentPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("persist_json_enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("persist_json_enabled", "persistJsonEnabled", "getPersistJsonEnabled", "setPersistJsonEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.publish_info", fields, PublishInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType storageBackingInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new OptionalType(new EnumType("com.vmware.content.library.storage_backing.type", StorageBacking.Type.class)));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("datastore_id", new OptionalType(new IdType("Datastore")));
      details = new StructType.FieldNameDetails("datastore_id", "datastoreId", "getDatastoreId", "setDatastoreId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_uri", new OptionalType(new UriType()));
      details = new StructType.FieldNameDetails("storage_uri", "storageUri", "getStorageUri", "setStorageUri");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("DATASTORE", Arrays.asList(new UnionValidator.FieldData("datastore_id", true)));
      caseFields.put("OTHER", Arrays.asList(new UnionValidator.FieldData("storage_uri", true)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.content.library.storage_backing", fields, StorageBacking.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType subscriptionInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("authentication_method", new OptionalType(new EnumType("com.vmware.content.library.subscription_info.authentication_method", SubscriptionInfo.AuthenticationMethod.class)));
      details = new StructType.FieldNameDetails("authentication_method", "authenticationMethod", "getAuthenticationMethod", "setAuthenticationMethod");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("automatic_sync_enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("automatic_sync_enabled", "automaticSyncEnabled", "getAutomaticSyncEnabled", "setAutomaticSyncEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("on_demand", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("on_demand", "onDemand", "getOnDemand", "setOnDemand");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("password", "password", "getPassword", "setPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssl_thumbprint", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ssl_thumbprint", "sslThumbprint", "getSslThumbprint", "setSslThumbprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("subscription_url", new OptionalType(new UriType()));
      details = new StructType.FieldNameDetails("subscription_url", "subscriptionUrl", "getSubscriptionUrl", "setSubscriptionUrl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("user_name", "userName", "getUserName", "setUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.subscription_info", fields, SubscriptionInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }
}

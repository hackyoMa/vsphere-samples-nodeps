package com.vmware.vcenter;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SetType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DatastoreDefinitions {
   public static final StructType info = infoInit();
   public static final StructType filterSpec = filterSpecInit();
   public static final StructType summary = summaryInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return DatastoreDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return DatastoreDefinitions.summary;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new EnumType("com.vmware.vcenter.datastore.type", DatastoreTypes.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("accessible", new BooleanType());
      details = new StructType.FieldNameDetails("accessible", "accessible", "getAccessible", "setAccessible");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("free_space", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("free_space", "freeSpace", "getFreeSpace", "setFreeSpace");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("multiple_host_access", new BooleanType());
      details = new StructType.FieldNameDetails("multiple_host_access", "multipleHostAccess", "getMultipleHostAccess", "setMultipleHostAccess");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("thin_provisioning_supported", new BooleanType());
      details = new StructType.FieldNameDetails("thin_provisioning_supported", "thinProvisioningSupported", "getThinProvisioningSupported", "setThinProvisioningSupported");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.datastore.info", fields, DatastoreTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType filterSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("datastores", new OptionalType(new SetType(new IdType("Datastore"))));
      details = new StructType.FieldNameDetails("datastores", "datastores", "getDatastores", "setDatastores");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("names", new OptionalType(new SetType(new StringType())));
      details = new StructType.FieldNameDetails("names", "names", "getNames", "setNames");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("types", new OptionalType(new SetType(new EnumType("com.vmware.vcenter.datastore.type", DatastoreTypes.Type.class))));
      details = new StructType.FieldNameDetails("types", "types", "getTypes", "setTypes");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("folders", new OptionalType(new SetType(new IdType("Folder"))));
      details = new StructType.FieldNameDetails("folders", "folders", "getFolders", "setFolders");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("datacenters", new OptionalType(new SetType(new IdType("Datacenter"))));
      details = new StructType.FieldNameDetails("datacenters", "datacenters", "getDatacenters", "setDatacenters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.datastore.filter_spec", fields, DatastoreTypes.FilterSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("datastore", new IdType("Datastore"));
      details = new StructType.FieldNameDetails("datastore", "datastore", "getDatastore", "setDatastore");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new EnumType("com.vmware.vcenter.datastore.type", DatastoreTypes.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("free_space", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("free_space", "freeSpace", "getFreeSpace", "setFreeSpace");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("capacity", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("capacity", "capacity", "getCapacity", "setCapacity");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.datastore.summary", fields, DatastoreTypes.Summary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("datastore", new IdType("Datastore"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/datastore/{datastore}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("datastore", "datastore");
      return operationDef;
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("filter", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return DatastoreDefinitions.filterSpec;
         }
      }));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/vcenter/datastore", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __listDef);
   }
}

package com.vmware.vcenter;

import com.vmware.vapi.bindings.type.IdType;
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

public class ResourcePoolDefinitions {
   public static final StructType info = infoInit();
   public static final StructType filterSpec = filterSpecInit();
   public static final StructType summary = summaryInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return ResourcePoolDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return ResourcePoolDefinitions.summary;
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
      fields.put("resource_pools", new SetType(new IdType("ResourcePool")));
      details = new StructType.FieldNameDetails("resource_pools", "resourcePools", "getResourcePools", "setResourcePools");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.resource_pool.info", fields, ResourcePoolTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType filterSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("resource_pools", new OptionalType(new SetType(new IdType("ResourcePool"))));
      details = new StructType.FieldNameDetails("resource_pools", "resourcePools", "getResourcePools", "setResourcePools");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("names", new OptionalType(new SetType(new StringType())));
      details = new StructType.FieldNameDetails("names", "names", "getNames", "setNames");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("parent_resource_pools", new OptionalType(new SetType(new IdType("ResourcePool"))));
      details = new StructType.FieldNameDetails("parent_resource_pools", "parentResourcePools", "getParentResourcePools", "setParentResourcePools");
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
      return new StructType("com.vmware.vcenter.resource_pool.filter_spec", fields, ResourcePoolTypes.FilterSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("resource_pool", new IdType("ResourcePool"));
      details = new StructType.FieldNameDetails("resource_pool", "resourcePool", "getResourcePool", "setResourcePool");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.resource_pool.summary", fields, ResourcePoolTypes.Summary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("resource_pool", new IdType("ResourcePool"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/resource-pool/{resource-pool}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("resource-pool", "resource_pool");
      return operationDef;
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("filter", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return ResourcePoolDefinitions.filterSpec;
         }
      }));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/vcenter/resource-pool", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __listDef);
   }
}

package com.vmware.vcenter.storage;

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

public class PoliciesDefinitions {
   public static final StructType filterSpec = filterSpecInit();
   public static final StructType summary = summaryInit();
   public static final StructType compatibleDatastoreInfo = compatibleDatastoreInfoInit();
   public static final StructType compatibilityInfo = compatibilityInfoInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return PoliciesDefinitions.summary;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __checkCompatibilityInput = __checkCompatibilityInputInit();
   public static final Type __checkCompatibilityOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return PoliciesDefinitions.compatibilityInfo;
      }
   };
   public static final OperationDef __checkCompatibilityDef = __checkCompatibilityDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType filterSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("policies", new OptionalType(new SetType(new IdType("com.vmware.vcenter.StoragePolicy"))));
      details = new StructType.FieldNameDetails("policies", "policies", "getPolicies", "setPolicies");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.storage.policies.filter_spec", fields, PoliciesTypes.FilterSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("policy", new IdType("com.vmware.vcenter.StoragePolicy"));
      details = new StructType.FieldNameDetails("policy", "policy", "getPolicy", "setPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new StringType());
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.storage.policies.summary", fields, PoliciesTypes.Summary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType compatibleDatastoreInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("datastore", new IdType("Datastore"));
      details = new StructType.FieldNameDetails("datastore", "datastore", "getDatastore", "setDatastore");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.storage.policies.compatible_datastore_info", fields, PoliciesTypes.CompatibleDatastoreInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType compatibilityInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("compatible_datastores", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return PoliciesDefinitions.compatibleDatastoreInfo;
         }
      }));
      details = new StructType.FieldNameDetails("compatible_datastores", "compatibleDatastores", "getCompatibleDatastores", "setCompatibleDatastores");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.storage.policies.compatibility_info", fields, PoliciesTypes.CompatibilityInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("filter", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return PoliciesDefinitions.filterSpec;
         }
      }));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/vcenter/storage/policies", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __checkCompatibilityInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("policy", new IdType("com.vmware.vcenter.StoragePolicy"));
      fields.put("datastores", new SetType(new IdType("Datastore")));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __checkCompatibilityDefInit() {
      OperationDef operationDef = new OperationDef("check_compatibility", "/vcenter/storage/policies/{policy}", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("policy", "policy");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef, __checkCompatibilityDef);
   }
}

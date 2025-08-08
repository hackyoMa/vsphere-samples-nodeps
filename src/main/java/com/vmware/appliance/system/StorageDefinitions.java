package com.vmware.appliance.system;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StorageDefinitions {
   public static final StructType storageMapping = storageMappingInit();
   public static final StructType storageChange = storageChangeInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return StorageDefinitions.storageMapping;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __resizeInput = __resizeInputInit();
   public static final Type __resizeOutput = new VoidType();
   public static final OperationDef __resizeDef = __resizeDefInit();
   public static final StructType __resizeExInput = __resizeExInputInit();
   public static final Type __resizeExOutput = new MapType(new StringType(), new TypeReference<StructType>() {
      public StructType resolve() {
         return StorageDefinitions.storageChange;
      }
   });
   public static final OperationDef __resizeExDef = __resizeExDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType storageMappingInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("disk", new IdType("com.vmware.appliance.system.storage"));
      details = new StructType.FieldNameDetails("disk", "disk", "getDisk", "setDisk");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("partition", new StringType());
      details = new StructType.FieldNameDetails("partition", "partition", "getPartition", "setPartition");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.system.storage.storage_mapping", fields, StorageTypes.StorageMapping.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType storageChangeInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("old_size", new IntegerType());
      details = new StructType.FieldNameDetails("old_size", "oldSize", "getOldSize", "setOldSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("new_size", new IntegerType());
      details = new StructType.FieldNameDetails("new_size", "newSize", "getNewSize", "setNewSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.system.storage.storage_change", fields, StorageTypes.StorageChange.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/appliance/system/storage", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __resizeInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __resizeDefInit() {
      OperationDef operationDef = new OperationDef("resize", "/appliance/system/storage/resize", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __resizeExInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __resizeExDefInit() {
      OperationDef operationDef = new OperationDef("resize_ex", "/appliance/system/storage?action=resize-ex", "POST", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef, __resizeDef, __resizeExDef);
   }
}

package com.vmware.content.library.item;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.UriType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StorageDefinitions {
   public static final StructType info = infoInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return StorageDefinitions.info;
      }
   });
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return StorageDefinitions.info;
      }
   });

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("storage_backing", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.StructDefinitions.storageBacking;
         }
      });
      details = new StructType.FieldNameDetails("storage_backing", "storageBacking", "getStorageBacking", "setStorageBacking");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("storage_uris", new ListType(new UriType()));
      details = new StructType.FieldNameDetails("storage_uris", "storageUris", "getStorageUris", "setStorageUris");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("checksum_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return FileDefinitions.checksumInfo;
         }
      }));
      details = new StructType.FieldNameDetails("checksum_info", "checksumInfo", "getChecksumInfo", "setChecksumInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("size", new IntegerType());
      details = new StructType.FieldNameDetails("size", "size", "getSize", "setSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cached", new BooleanType());
      details = new StructType.FieldNameDetails("cached", "cached", "getCached", "setCached");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new StringType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.item.storage.info", fields, StorageTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("library_item_id", new IdType("com.vmware.content.library.Item"));
      fields.put("file_name", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("library_item_id", new IdType("com.vmware.content.library.Item"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}

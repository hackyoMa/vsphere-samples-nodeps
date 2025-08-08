package com.vmware.content.library.item.downloadsession;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FileDefinitions {
   public static final StructType info = infoInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return FileDefinitions.info;
      }
   });
   public static final StructType __prepareInput = __prepareInputInit();
   public static final Type __prepareOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return FileDefinitions.info;
      }
   };
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return FileDefinitions.info;
      }
   };

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("size", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("size", "size", "getSize", "setSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("bytes_transferred", new IntegerType());
      details = new StructType.FieldNameDetails("bytes_transferred", "bytesTransferred", "getBytesTransferred", "setBytesTransferred");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("status", new EnumType("com.vmware.content.library.item.downloadsession.file.prepare_status", FileTypes.PrepareStatus.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("download_endpoint", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.item.StructDefinitions.transferEndpoint;
         }
      }));
      details = new StructType.FieldNameDetails("download_endpoint", "downloadEndpoint", "getDownloadEndpoint", "setDownloadEndpoint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("checksum_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.item.FileDefinitions.checksumInfo;
         }
      }));
      details = new StructType.FieldNameDetails("checksum_info", "checksumInfo", "getChecksumInfo", "setChecksumInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error_message", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("error_message", "errorMessage", "getErrorMessage", "setErrorMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.item.downloadsession.file.info", fields, FileTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("download_session_id", new IdType("com.vmware.content.library.item.DownloadSession"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __prepareInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("download_session_id", new IdType("com.vmware.content.library.item.DownloadSession"));
      fields.put("file_name", new StringType());
      fields.put("endpoint_type", new OptionalType(new EnumType("com.vmware.content.library.item.downloadsession.file.endpoint_type", FileTypes.EndpointType.class)));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("download_session_id", new IdType("com.vmware.content.library.item.DownloadSession"));
      fields.put("file_name", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}

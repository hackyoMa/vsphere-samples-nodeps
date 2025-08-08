package com.vmware.content.library.item.updatesession;

import com.vmware.content.library.item.TransferStatus;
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
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FileDefinitions {
   public static final StructType addSpec = addSpecInit();
   public static final StructType info = infoInit();
   public static final StructType validationError = validationErrorInit();
   public static final StructType validationResult = validationResultInit();
   public static final StructType __validateInput = __validateInputInit();
   public static final Type __validateOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return FileDefinitions.validationResult;
      }
   };
   public static final StructType __addInput = __addInputInit();
   public static final Type __addOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return FileDefinitions.info;
      }
   };
   public static final StructType __removeInput = __removeInputInit();
   public static final Type __removeOutput = new VoidType();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return FileDefinitions.info;
      }
   });
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return FileDefinitions.info;
      }
   };

   private static StructType addSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("source_type", new EnumType("com.vmware.content.library.item.updatesession.file.source_type", FileTypes.SourceType.class));
      details = new StructType.FieldNameDetails("source_type", "sourceType", "getSourceType", "setSourceType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("source_endpoint", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.item.StructDefinitions.transferEndpoint;
         }
      }));
      details = new StructType.FieldNameDetails("source_endpoint", "sourceEndpoint", "getSourceEndpoint", "setSourceEndpoint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("size", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("size", "size", "getSize", "setSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("checksum_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.item.FileDefinitions.checksumInfo;
         }
      }));
      details = new StructType.FieldNameDetails("checksum_info", "checksumInfo", "getChecksumInfo", "setChecksumInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("PULL", Arrays.asList(new UnionValidator.FieldData("source_endpoint", false)));
      caseFields.put("NONE", Arrays.asList());
      caseFields.put("PUSH", Arrays.asList());
      validators.add(new UnionValidator("source_type", caseFields));
      return new StructType("com.vmware.content.library.item.updatesession.file.add_spec", fields, FileTypes.AddSpec.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("source_type", new EnumType("com.vmware.content.library.item.updatesession.file.source_type", FileTypes.SourceType.class));
      details = new StructType.FieldNameDetails("source_type", "sourceType", "getSourceType", "setSourceType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("size", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("size", "size", "getSize", "setSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("checksum_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.item.FileDefinitions.checksumInfo;
         }
      }));
      details = new StructType.FieldNameDetails("checksum_info", "checksumInfo", "getChecksumInfo", "setChecksumInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("source_endpoint", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.item.StructDefinitions.transferEndpoint;
         }
      }));
      details = new StructType.FieldNameDetails("source_endpoint", "sourceEndpoint", "getSourceEndpoint", "setSourceEndpoint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("upload_endpoint", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.item.StructDefinitions.transferEndpoint;
         }
      }));
      details = new StructType.FieldNameDetails("upload_endpoint", "uploadEndpoint", "getUploadEndpoint", "setUploadEndpoint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("bytes_transferred", new IntegerType());
      details = new StructType.FieldNameDetails("bytes_transferred", "bytesTransferred", "getBytesTransferred", "setBytesTransferred");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("status", new EnumType("com.vmware.content.library.item.transfer_status", TransferStatus.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error_message", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("error_message", "errorMessage", "getErrorMessage", "setErrorMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("PULL", Arrays.asList(new UnionValidator.FieldData("source_endpoint", false)));
      caseFields.put("PUSH", Arrays.asList(new UnionValidator.FieldData("upload_endpoint", false)));
      caseFields.put("NONE", Arrays.asList());
      validators.add(new UnionValidator("source_type", caseFields));
      return new StructType("com.vmware.content.library.item.updatesession.file.info", fields, FileTypes.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType validationErrorInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error_message", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("error_message", "errorMessage", "getErrorMessage", "setErrorMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.item.updatesession.file.validation_error", fields, FileTypes.ValidationError.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType validationResultInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("has_errors", new BooleanType());
      details = new StructType.FieldNameDetails("has_errors", "hasErrors", "getHasErrors", "setHasErrors");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("missing_files", new SetType(new StringType()));
      details = new StructType.FieldNameDetails("missing_files", "missingFiles", "getMissingFiles", "setMissingFiles");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("invalid_files", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return FileDefinitions.validationError;
         }
      }));
      details = new StructType.FieldNameDetails("invalid_files", "invalidFiles", "getInvalidFiles", "setInvalidFiles");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.item.updatesession.file.validation_result", fields, FileTypes.ValidationResult.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __validateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("update_session_id", new IdType("com.vmware.content.library.item.UpdateSession"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __addInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("update_session_id", new IdType("com.vmware.content.library.item.UpdateSession"));
      fields.put("file_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return FileDefinitions.addSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __removeInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("update_session_id", new IdType("com.vmware.content.library.item.UpdateSession"));
      fields.put("file_name", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("update_session_id", new IdType("com.vmware.content.library.item.UpdateSession"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("update_session_id", new IdType("com.vmware.content.library.item.UpdateSession"));
      fields.put("file_name", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}

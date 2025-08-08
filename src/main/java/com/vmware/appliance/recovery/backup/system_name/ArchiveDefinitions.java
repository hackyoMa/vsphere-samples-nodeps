package com.vmware.appliance.recovery.backup.system_name;

import com.vmware.vapi.bindings.type.DateTimeType;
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
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ArchiveDefinitions {
   public static final StructType info = infoInit();
   public static final StructType summary = summaryInit();
   public static final StructType filterSpec = filterSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return ArchiveDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return ArchiveDefinitions.summary;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("timestamp", new DateTimeType());
      details = new StructType.FieldNameDetails("timestamp", "timestamp", "getTimestamp", "setTimestamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location", new UriType());
      details = new StructType.FieldNameDetails("location", "location", "getLocation", "setLocation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("parts", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("parts", "parts", "getParts", "setParts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new StringType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("system_name", new IdType("com.vmware.appliance.recovery.backup.system_name"));
      details = new StructType.FieldNameDetails("system_name", "systemName", "getSystemName", "setSystemName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("comment", new StringType());
      details = new StructType.FieldNameDetails("comment", "comment", "getComment", "setComment");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.system_name.archive.info", fields, ArchiveTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("archive", new IdType("com.vmware.appliance.recovery.backup.system_name.archive"));
      details = new StructType.FieldNameDetails("archive", "archive", "getArchive", "setArchive");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("timestamp", new DateTimeType());
      details = new StructType.FieldNameDetails("timestamp", "timestamp", "getTimestamp", "setTimestamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new StringType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("comment", new StringType());
      details = new StructType.FieldNameDetails("comment", "comment", "getComment", "setComment");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.system_name.archive.summary", fields, ArchiveTypes.Summary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType filterSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("start_timestamp", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("start_timestamp", "startTimestamp", "getStartTimestamp", "setStartTimestamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("end_timestamp", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("end_timestamp", "endTimestamp", "getEndTimestamp", "setEndTimestamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("comment_substring", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("comment_substring", "commentSubstring", "getCommentSubstring", "setCommentSubstring");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("max_results", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("max_results", "maxResults", "getMaxResults", "setMaxResults");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.system_name.archive.filter_spec", fields, ArchiveTypes.FilterSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.appliance.recovery.backup.StructDefinitions.locationSpec;
         }
      });
      fields.put("system_name", new IdType("com.vmware.appliance.recovery.backup.system_name"));
      fields.put("archive", new IdType("com.vmware.appliance.recovery.backup.system_name.archive"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/recovery/backup/system-name/{systemName}/archives/{archive}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("systemName", "system_name");
      operationDef.registerPathVariable("archive", "archive");
      return operationDef;
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("loc_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.appliance.recovery.backup.StructDefinitions.locationSpec;
         }
      });
      fields.put("system_name", new IdType("com.vmware.appliance.recovery.backup.system_name"));
      fields.put("filter_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return ArchiveDefinitions.filterSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/appliance/recovery/backup/system-name/{systemName}/archives", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("systemName", "system_name");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __listDef);
   }
}

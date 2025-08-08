package com.vmware.appliance.recovery.backup;

import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SecretType;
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

public class JobDefinitions {
   public static final StructType localizableMessage = localizableMessageInit();
   public static final StructType returnResult = returnResultInit();
   public static final StructType backupRequest = backupRequestInit();
   public static final StructType backupJobStatus = backupJobStatusInit();
   public static final StructType __cancelInput = __cancelInputInit();
   public static final Type __cancelOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return JobDefinitions.returnResult;
      }
   };
   public static final OperationDef __cancelDef = __cancelDefInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return JobDefinitions.backupJobStatus;
      }
   };
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new IdType("com.vmware.appliance.recovery.backup.job"));
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return JobDefinitions.backupJobStatus;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType localizableMessageInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_message", new StringType());
      details = new StructType.FieldNameDetails("default_message", "defaultMessage", "getDefaultMessage", "setDefaultMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("args", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("args", "args", "getArgs", "setArgs");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.job.localizable_message", fields, JobTypes.LocalizableMessage.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType returnResultInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new EnumType("com.vmware.appliance.recovery.backup.job.return_status", JobTypes.ReturnStatus.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return JobDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.job.return_result", fields, JobTypes.ReturnResult.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType backupRequestInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("parts", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("parts", "parts", "getParts", "setParts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("backup_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("backup_password", "backupPassword", "getBackupPassword", "setBackupPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_type", new EnumType("com.vmware.appliance.recovery.backup.job.location_type", JobTypes.LocationType.class));
      details = new StructType.FieldNameDetails("location_type", "locationType", "getLocationType", "setLocationType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location", new StringType());
      details = new StructType.FieldNameDetails("location", "location", "getLocation", "setLocation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_user", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("location_user", "locationUser", "getLocationUser", "setLocationUser");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("location_password", "locationPassword", "getLocationPassword", "setLocationPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("comment", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("comment", "comment", "getComment", "setComment");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.job.backup_request", fields, JobTypes.BackupRequest.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType backupJobStatusInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("state", new EnumType("com.vmware.appliance.recovery.backup.job.backup_restore_process_state", JobTypes.BackupRestoreProcessState.class));
      details = new StructType.FieldNameDetails("state", "state", "getState", "setState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return JobDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("progress", new IntegerType());
      details = new StructType.FieldNameDetails("progress", "progress", "getProgress", "setProgress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("start_time", new DateTimeType());
      details = new StructType.FieldNameDetails("start_time", "startTime", "getStartTime", "setStartTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("end_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("end_time", "endTime", "getEndTime", "setEndTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.job.backup_job_status", fields, JobTypes.BackupJobStatus.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __cancelInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("id", new IdType("com.vmware.appliance.recovery.backup.job"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __cancelDefInit() {
      OperationDef operationDef = new OperationDef("cancel", "/appliance/recovery/backup/job/{id}/cancel", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("id", "id");
      return operationDef;
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("piece", new TypeReference<StructType>() {
         public StructType resolve() {
            return JobDefinitions.backupRequest;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/appliance/recovery/backup/job", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/appliance/recovery/backup/job", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("id", new IdType("com.vmware.appliance.recovery.backup.job"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/recovery/backup/job/{id}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("id", "id");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__cancelDef, __createDef, __listDef, __getDef);
   }
}

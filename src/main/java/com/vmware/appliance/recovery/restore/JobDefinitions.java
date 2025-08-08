package com.vmware.appliance.recovery.restore;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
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
   public static final StructType restoreRequest = restoreRequestInit();
   public static final StructType restoreJobStatus = restoreJobStatusInit();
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
         return JobDefinitions.restoreJobStatus;
      }
   };
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return JobDefinitions.restoreJobStatus;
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
      return new StructType("com.vmware.appliance.recovery.restore.job.localizable_message", fields, JobTypes.LocalizableMessage.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType returnResultInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new EnumType("com.vmware.appliance.recovery.restore.job.return_status", JobTypes.ReturnStatus.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return JobDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.restore.job.return_result", fields, JobTypes.ReturnResult.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType restoreRequestInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("backup_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("backup_password", "backupPassword", "getBackupPassword", "setBackupPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_type", new EnumType("com.vmware.appliance.recovery.restore.job.location_type", JobTypes.LocationType.class));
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
      fields.put("sso_admin_user_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sso_admin_user_name", "ssoAdminUserName", "getSsoAdminUserName", "setSsoAdminUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_admin_user_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("sso_admin_user_password", "ssoAdminUserPassword", "getSsoAdminUserPassword", "setSsoAdminUserPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ignore_warnings", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("ignore_warnings", "ignoreWarnings", "getIgnoreWarnings", "setIgnoreWarnings");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.restore.job.restore_request", fields, JobTypes.RestoreRequest.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType restoreJobStatusInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("state", new EnumType("com.vmware.appliance.recovery.restore.job.backup_restore_process_state", JobTypes.BackupRestoreProcessState.class));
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
      return new StructType("com.vmware.appliance.recovery.restore.job.restore_job_status", fields, JobTypes.RestoreJobStatus.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __cancelInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __cancelDefInit() {
      OperationDef operationDef = new OperationDef("cancel", "/appliance/recovery/restore/job/cancel", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("piece", new TypeReference<StructType>() {
         public StructType resolve() {
            return JobDefinitions.restoreRequest;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/appliance/recovery/restore/job", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/recovery/restore/job", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__cancelDef, __createDef, __getDef);
   }
}

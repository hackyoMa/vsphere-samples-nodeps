package com.vmware.appliance.recovery.backup;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SecretType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.UriType;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SchedulesDefinitions {
   public static final StructType retentionInfo = retentionInfoInit();
   public static final StructType recurrenceInfo = recurrenceInfoInit();
   public static final StructType createSpec = createSpecInit();
   public static final StructType info = infoInit();
   public static final StructType updateSpec = updateSpecInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new MapType(new IdType("com.vmware.appliance.recovery.backup.schedule"), new TypeReference<StructType>() {
      public StructType resolve() {
         return SchedulesDefinitions.info;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __runInput = __runInputInit();
   public static final Type __runOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return JobDefinitions.backupJobStatus;
      }
   };
   public static final OperationDef __runDef = __runDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return SchedulesDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new VoidType();
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final OperationDef __updateDef = __updateDefInit();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType retentionInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("max_count", new IntegerType());
      details = new StructType.FieldNameDetails("max_count", "maxCount", "getMaxCount", "setMaxCount");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.schedules.retention_info", fields, SchedulesTypes.RetentionInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType recurrenceInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("minute", new IntegerType());
      details = new StructType.FieldNameDetails("minute", "minute", "getMinute", "setMinute");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hour", new IntegerType());
      details = new StructType.FieldNameDetails("hour", "hour", "getHour", "setHour");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("days", new OptionalType(new ListType(new EnumType("com.vmware.appliance.recovery.backup.schedules.day_of_week", SchedulesTypes.DayOfWeek.class))));
      details = new StructType.FieldNameDetails("days", "days", "getDays", "setDays");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.schedules.recurrence_info", fields, SchedulesTypes.RecurrenceInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("parts", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("parts", "parts", "getParts", "setParts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("backup_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("backup_password", "backupPassword", "getBackupPassword", "setBackupPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location", new UriType());
      details = new StructType.FieldNameDetails("location", "location", "getLocation", "setLocation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_user", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("location_user", "locationUser", "getLocationUser", "setLocationUser");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("location_password", "locationPassword", "getLocationPassword", "setLocationPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enable", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enable", "enable", "getEnable", "setEnable");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("recurrence_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return SchedulesDefinitions.recurrenceInfo;
         }
      }));
      details = new StructType.FieldNameDetails("recurrence_info", "recurrenceInfo", "getRecurrenceInfo", "setRecurrenceInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("retention_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return SchedulesDefinitions.retentionInfo;
         }
      }));
      details = new StructType.FieldNameDetails("retention_info", "retentionInfo", "getRetentionInfo", "setRetentionInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.schedules.create_spec", fields, SchedulesTypes.CreateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("parts", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("parts", "parts", "getParts", "setParts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location", new UriType());
      details = new StructType.FieldNameDetails("location", "location", "getLocation", "setLocation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_user", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("location_user", "locationUser", "getLocationUser", "setLocationUser");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enable", new BooleanType());
      details = new StructType.FieldNameDetails("enable", "enable", "getEnable", "setEnable");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("recurrence_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return SchedulesDefinitions.recurrenceInfo;
         }
      }));
      details = new StructType.FieldNameDetails("recurrence_info", "recurrenceInfo", "getRecurrenceInfo", "setRecurrenceInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("retention_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return SchedulesDefinitions.retentionInfo;
         }
      }));
      details = new StructType.FieldNameDetails("retention_info", "retentionInfo", "getRetentionInfo", "setRetentionInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.schedules.info", fields, SchedulesTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("parts", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("parts", "parts", "getParts", "setParts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("backup_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("backup_password", "backupPassword", "getBackupPassword", "setBackupPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location", new OptionalType(new UriType()));
      details = new StructType.FieldNameDetails("location", "location", "getLocation", "setLocation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_user", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("location_user", "locationUser", "getLocationUser", "setLocationUser");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("location_password", "locationPassword", "getLocationPassword", "setLocationPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enable", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enable", "enable", "getEnable", "setEnable");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("recurrence_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return SchedulesDefinitions.recurrenceInfo;
         }
      }));
      details = new StructType.FieldNameDetails("recurrence_info", "recurrenceInfo", "getRecurrenceInfo", "setRecurrenceInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("retention_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return SchedulesDefinitions.retentionInfo;
         }
      }));
      details = new StructType.FieldNameDetails("retention_info", "retentionInfo", "getRetentionInfo", "setRetentionInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.schedules.update_spec", fields, SchedulesTypes.UpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/appliance/recovery/backup/schedules", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __runInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("schedule", new IdType("com.vmware.appliance.recovery.backup.schedule"));
      fields.put("comment", new OptionalType(new StringType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __runDefInit() {
      OperationDef operationDef = new OperationDef("run", "/appliance/recovery/backup/schedules/{schedule}?action=run", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("schedule", "schedule");
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("schedule", new IdType("com.vmware.appliance.recovery.backup.schedule"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/recovery/backup/schedules/{schedule}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("schedule", "schedule");
      return operationDef;
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("schedule", new IdType("com.vmware.appliance.recovery.backup.schedule"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return SchedulesDefinitions.createSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/appliance/recovery/backup/schedules/{schedule}", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("schedule", "schedule");
      return operationDef;
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("schedule", new IdType("com.vmware.appliance.recovery.backup.schedule"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return SchedulesDefinitions.updateSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/appliance/recovery/backup/schedules/update/{schedule}", "PUT", (String)null, (String)null);
      operationDef.registerPathVariable("schedule", "schedule");
      return operationDef;
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("schedule", new IdType("com.vmware.appliance.recovery.backup.schedule"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/appliance/recovery/backup/schedules/{schedule}", "DELETE", (String)null, (String)null);
      operationDef.registerPathVariable("schedule", "schedule");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef, __runDef, __getDef, __createDef, __updateDef, __deleteDef);
   }
}

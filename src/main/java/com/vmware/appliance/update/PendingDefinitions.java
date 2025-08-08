package com.vmware.appliance.update;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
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
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PendingDefinitions {
   public static final StructType info = infoInit();
   public static final StructType question = questionInit();
   public static final StructType precheckResult = precheckResultInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return StructDefinitions.summary;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return PendingDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __precheckInput = __precheckInputInit();
   public static final Type __precheckOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return PendingDefinitions.precheckResult;
      }
   };
   public static final OperationDef __precheckDef = __precheckDefInit();
   public static final StructType __stageInput = __stageInputInit();
   public static final Type __stageOutput = new VoidType();
   public static final OperationDef __stageDef = __stageDefInit();
   public static final StructType __validateInput = __validateInputInit();
   public static final Type __validateOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.appliance.StructDefinitions.notifications;
      }
   };
   public static final OperationDef __validateDef = __validateDefInit();
   public static final StructType __installInput = __installInputInit();
   public static final Type __installOutput = new VoidType();
   public static final OperationDef __installDef = __installDefInit();
   public static final StructType __stageAndInstallInput = __stageAndInstallInputInit();
   public static final Type __stageAndInstallOutput = new VoidType();
   public static final OperationDef __stageAndInstallDef = __stageAndInstallDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("contents", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("contents", "contents", "getContents", "setContents");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("services_will_be_stopped", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.serviceInfo;
         }
      }));
      details = new StructType.FieldNameDetails("services_will_be_stopped", "servicesWillBeStopped", "getServicesWillBeStopped", "setServicesWillBeStopped");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("eulas", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("eulas", "eulas", "getEulas", "setEulas");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("staged", new BooleanType());
      details = new StructType.FieldNameDetails("staged", "staged", "getStaged", "setStaged");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("priority", new EnumType("com.vmware.appliance.update.common_info.priority", CommonInfo.Priority.class));
      details = new StructType.FieldNameDetails("priority", "priority", "getPriority", "setPriority");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("severity", new EnumType("com.vmware.appliance.update.common_info.severity", CommonInfo.Severity.class));
      details = new StructType.FieldNameDetails("severity", "severity", "getSeverity", "setSeverity");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("update_type", new EnumType("com.vmware.appliance.update.common_info.category", CommonInfo.Category.class));
      details = new StructType.FieldNameDetails("update_type", "updateType", "getUpdateType", "setUpdateType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("release_date", new DateTimeType());
      details = new StructType.FieldNameDetails("release_date", "releaseDate", "getReleaseDate", "setReleaseDate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("reboot_required", new BooleanType());
      details = new StructType.FieldNameDetails("reboot_required", "rebootRequired", "getRebootRequired", "setRebootRequired");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("size", new IntegerType());
      details = new StructType.FieldNameDetails("size", "size", "getSize", "setSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.update.pending.info", fields, PendingTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType questionInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("data_item", new IdType("com.vmware.applicance.update.pending.dataitem"));
      details = new StructType.FieldNameDetails("data_item", "dataItem", "getDataItem", "setDataItem");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("text", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("text", "text", "getText", "setText");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new EnumType("com.vmware.appliance.update.pending.question.input_type", PendingTypes.Question.InputType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("allowed_values", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("allowed_values", "allowedValues", "getAllowedValues", "setAllowedValues");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("regexp", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("regexp", "regexp", "getRegexp", "setRegexp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_answer", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("default_answer", "defaultAnswer", "getDefaultAnswer", "setDefaultAnswer");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("PLAIN_TEXT", Arrays.asList(new UnionValidator.FieldData("allowed_values", true), new UnionValidator.FieldData("regexp", true), new UnionValidator.FieldData("default_answer", true)));
      caseFields.put("BOOLEAN", Arrays.asList());
      caseFields.put("PASSWORD", Arrays.asList());
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.appliance.update.pending.question", fields, PendingTypes.Question.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType precheckResultInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("check_time", new DateTimeType());
      details = new StructType.FieldNameDetails("check_time", "checkTime", "getCheckTime", "setCheckTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("estimated_time_to_install", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("estimated_time_to_install", "estimatedTimeToInstall", "getEstimatedTimeToInstall", "setEstimatedTimeToInstall");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("estimated_time_to_rollback", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("estimated_time_to_rollback", "estimatedTimeToRollback", "getEstimatedTimeToRollback", "setEstimatedTimeToRollback");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("reboot_required", new BooleanType());
      details = new StructType.FieldNameDetails("reboot_required", "rebootRequired", "getRebootRequired", "setRebootRequired");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("issues", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.appliance.StructDefinitions.notifications;
         }
      }));
      details = new StructType.FieldNameDetails("issues", "issues", "getIssues", "setIssues");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("questions", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return PendingDefinitions.question;
         }
      }));
      details = new StructType.FieldNameDetails("questions", "questions", "getQuestions", "setQuestions");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.update.pending.precheck_result", fields, PendingTypes.PrecheckResult.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("source_type", new EnumType("com.vmware.appliance.update.pending.source_type", PendingTypes.SourceType.class));
      fields.put("url", new OptionalType(new StringType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/appliance/update/pending", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("version", new IdType("com.vmware.appliance.update.pending"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/update/pending/{version}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("version", "version");
      return operationDef;
   }

   private static StructType __precheckInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("version", new IdType("com.vmware.appliance.update.pending"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __precheckDefInit() {
      OperationDef operationDef = new OperationDef("precheck", "/appliance/update/pending/{version}?action=precheck", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("version", "version");
      return operationDef;
   }

   private static StructType __stageInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("version", new IdType("com.vmware.appliance.update.pending"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __stageDefInit() {
      OperationDef operationDef = new OperationDef("stage", "/appliance/update/pending/{version}?action=stage", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("version", "version");
      return operationDef;
   }

   private static StructType __validateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("version", new IdType("com.vmware.appliance.update.pending"));
      fields.put("user_data", new MapType(new IdType("com.vmware.applicance.update.pending.dataitem"), new StringType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __validateDefInit() {
      OperationDef operationDef = new OperationDef("validate", "/appliance/update/pending/{version}?action=validate", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("version", "version");
      return operationDef;
   }

   private static StructType __installInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("version", new IdType("com.vmware.appliance.update.pending"));
      fields.put("user_data", new MapType(new IdType("com.vmware.applicance.update.pending.dataitem"), new StringType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __installDefInit() {
      OperationDef operationDef = new OperationDef("install", "/appliance/update/pending/{version}?action=install", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("version", "version");
      return operationDef;
   }

   private static StructType __stageAndInstallInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("version", new IdType("com.vmware.appliance.update.pending"));
      fields.put("user_data", new MapType(new IdType("com.vmware.applicance.update.pending.dataitem"), new StringType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __stageAndInstallDefInit() {
      OperationDef operationDef = new OperationDef("stage_and_install", "/appliance/update/pending/{version}?action=stage-and-install", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("version", "version");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef, __getDef, __precheckDef, __stageDef, __validateDef, __installDef, __stageAndInstallDef);
   }
}

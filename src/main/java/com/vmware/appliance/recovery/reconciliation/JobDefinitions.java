package com.vmware.appliance.recovery.reconciliation;

import com.vmware.vapi.bindings.type.AnyErrorType;
import com.vmware.vapi.bindings.type.BooleanType;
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
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class JobDefinitions {
   public static final StructType createSpec = createSpecInit();
   public static final StructType info = infoInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return JobDefinitions.info;
      }
   };
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return JobDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType createSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("sso_admin_user_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sso_admin_user_name", "ssoAdminUserName", "getSsoAdminUserName", "setSsoAdminUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_admin_user_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("sso_admin_user_password", "ssoAdminUserPassword", "getSsoAdminUserPassword", "setSsoAdminUserPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ignore_warnings", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("ignore_warnings", "ignoreWarnings", "getIgnoreWarnings", "setIgnoreWarnings");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.reconciliation.job.create_spec", fields, JobTypes.CreateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("description", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("service", new IdType("com.vmware.appliance.recovery.reconciliation.job"));
      details = new StructType.FieldNameDetails("service", "service", "getService", "setService");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("operation", new StringType());
      details = new StructType.FieldNameDetails("operation", "operation", "getOperation", "setOperation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("parent", new OptionalType(new IdType("com.vmware.appliance.recovery.reconciliation.job")));
      details = new StructType.FieldNameDetails("parent", "parent", "getParent", "setParent");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("target", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      }));
      details = new StructType.FieldNameDetails("target", "target", "getTarget", "setTarget");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("status", new EnumType("com.vmware.appliance.recovery.reconciliation.job.status", JobTypes.Status.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cancelable", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("cancelable", "cancelable", "getCancelable", "setCancelable");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error", new OptionalType(new AnyErrorType()));
      details = new StructType.FieldNameDetails("error", "error", "getError", "setError");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("start_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("start_time", "startTime", "getStartTime", "setStartTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("end_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("end_time", "endTime", "getEndTime", "setEndTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("progress", new IntegerType());
      details = new StructType.FieldNameDetails("progress", "progress", "getProgress", "setProgress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("FAILED", Arrays.asList(new UnionValidator.FieldData("error", true), new UnionValidator.FieldData("start_time", false), new UnionValidator.FieldData("end_time", false)));
      caseFields.put("RUNNING", Arrays.asList(new UnionValidator.FieldData("start_time", false)));
      caseFields.put("SUCCEEDED", Arrays.asList(new UnionValidator.FieldData("start_time", false), new UnionValidator.FieldData("end_time", false)));
      caseFields.put("NONE", Arrays.asList());
      validators.add(new UnionValidator("status", caseFields));
      return new StructType("com.vmware.appliance.recovery.reconciliation.job.info", fields, JobTypes.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return JobDefinitions.createSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/appliance/recovery/reconciliation/job", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/recovery/reconciliation/job", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__createDef, __getDef);
   }
}

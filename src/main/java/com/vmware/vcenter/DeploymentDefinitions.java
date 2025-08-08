package com.vmware.vcenter;

import com.vmware.cis.task.Status;
import com.vmware.vapi.bindings.type.AnyErrorType;
import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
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
import com.vmware.vcenter.deployment.ApplianceState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DeploymentDefinitions {
   public static final StructType task = taskInit();
   public static final StructType info = infoInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return DeploymentDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __rollbackInput = __rollbackInputInit();
   public static final Type __rollbackOutput = new VoidType();
   public static final OperationDef __rollbackDef = __rollbackDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType taskInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("progress", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.cis.task.StructDefinitions.progress;
         }
      }));
      details = new StructType.FieldNameDetails("progress", "progress", "getProgress", "setProgress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("result", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vcenter.deployment.StructDefinitions.notifications;
         }
      }));
      details = new StructType.FieldNameDetails("result", "result", "getResult", "setResult");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("service", new IdType("com.vmware.vapi.service"));
      details = new StructType.FieldNameDetails("service", "service", "getService", "setService");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("operation", new IdType("com.vmware.vapi.operation"));
      details = new StructType.FieldNameDetails("operation", "operation", "getOperation", "setOperation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("parent", new OptionalType(new IdType("com.vmware.cis.task")));
      details = new StructType.FieldNameDetails("parent", "parent", "getParent", "setParent");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("target", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      }));
      details = new StructType.FieldNameDetails("target", "target", "getTarget", "setTarget");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("status", new EnumType("com.vmware.cis.task.status", Status.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cancelable", new BooleanType());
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
      fields.put("user", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("user", "user", "getUser", "setUser");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("RUNNING", Arrays.asList(new UnionValidator.FieldData("progress", false), new UnionValidator.FieldData("result", true), new UnionValidator.FieldData("start_time", false)));
      caseFields.put("BLOCKED", Arrays.asList(new UnionValidator.FieldData("progress", false), new UnionValidator.FieldData("result", true), new UnionValidator.FieldData("start_time", false)));
      caseFields.put("SUCCEEDED", Arrays.asList(new UnionValidator.FieldData("progress", false), new UnionValidator.FieldData("result", true), new UnionValidator.FieldData("start_time", false), new UnionValidator.FieldData("end_time", false)));
      caseFields.put("FAILED", Arrays.asList(new UnionValidator.FieldData("progress", false), new UnionValidator.FieldData("result", true), new UnionValidator.FieldData("error", true), new UnionValidator.FieldData("start_time", false), new UnionValidator.FieldData("end_time", false)));
      caseFields.put("PENDING", Arrays.asList());
      validators.add(new UnionValidator("status", caseFields));
      return new StructType("com.vmware.vcenter.deployment.task", fields, DeploymentTypes.Task.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("state", new EnumType("com.vmware.vcenter.deployment.appliance_state", ApplianceState.class));
      details = new StructType.FieldNameDetails("state", "state", "getState", "setState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("progress", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.cis.task.StructDefinitions.progress;
         }
      }));
      details = new StructType.FieldNameDetails("progress", "progress", "getProgress", "setProgress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("subtask_order", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("subtask_order", "subtaskOrder", "getSubtaskOrder", "setSubtaskOrder");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("subtasks", new OptionalType(new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return DeploymentDefinitions.task;
         }
      })));
      details = new StructType.FieldNameDetails("subtasks", "subtasks", "getSubtasks", "setSubtasks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("service", new IdType("com.vmware.vapi.service"));
      details = new StructType.FieldNameDetails("service", "service", "getService", "setService");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("operation", new IdType("com.vmware.vapi.operation"));
      details = new StructType.FieldNameDetails("operation", "operation", "getOperation", "setOperation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("parent", new OptionalType(new IdType("com.vmware.cis.task")));
      details = new StructType.FieldNameDetails("parent", "parent", "getParent", "setParent");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("target", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      }));
      details = new StructType.FieldNameDetails("target", "target", "getTarget", "setTarget");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("status", new EnumType("com.vmware.cis.task.status", Status.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cancelable", new BooleanType());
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
      fields.put("user", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("user", "user", "getUser", "setUser");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("RUNNING", Arrays.asList(new UnionValidator.FieldData("progress", false), new UnionValidator.FieldData("start_time", false)));
      caseFields.put("BLOCKED", Arrays.asList(new UnionValidator.FieldData("progress", false), new UnionValidator.FieldData("start_time", false)));
      caseFields.put("SUCCEEDED", Arrays.asList(new UnionValidator.FieldData("progress", false), new UnionValidator.FieldData("start_time", false), new UnionValidator.FieldData("end_time", false)));
      caseFields.put("FAILED", Arrays.asList(new UnionValidator.FieldData("progress", false), new UnionValidator.FieldData("error", true), new UnionValidator.FieldData("start_time", false), new UnionValidator.FieldData("end_time", false)));
      caseFields.put("PENDING", Arrays.asList());
      validators.add(new UnionValidator("status", caseFields));
      return new StructType("com.vmware.vcenter.deployment.info", fields, DeploymentTypes.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/deployment", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __rollbackInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __rollbackDefInit() {
      OperationDef operationDef = new OperationDef("rollback", "/vcenter/deployment?action=rollback", "POST", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __rollbackDef);
   }
}

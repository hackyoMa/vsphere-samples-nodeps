package com.vmware.appliance;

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
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType notification = notificationInit();
   public static final StructType notifications = notificationsInit();
   public static final StructType subtaskInfo = subtaskInfoInit();
   public static final StructType taskInfo = taskInfoInit();

   private static StructType notificationInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("time", "time", "getTime", "setTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("message", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("message", "message", "getMessage", "setMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("resolution", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("resolution", "resolution", "getResolution", "setResolution");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.notification", fields, Notification.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType notificationsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("info", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.notification;
         }
      })));
      details = new StructType.FieldNameDetails("info", "info", "getInfo", "setInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("warnings", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.notification;
         }
      })));
      details = new StructType.FieldNameDetails("warnings", "warnings", "getWarnings", "setWarnings");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("errors", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.notification;
         }
      })));
      details = new StructType.FieldNameDetails("errors", "errors", "getErrors", "setErrors");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.notifications", fields, Notifications.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType subtaskInfoInit() {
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
            return StructDefinitions.notifications;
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
      return new StructType("com.vmware.appliance.subtask_info", fields, SubtaskInfo.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType taskInfoInit() {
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
      fields.put("subtask_order", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("subtask_order", "subtaskOrder", "getSubtaskOrder", "setSubtaskOrder");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("subtasks", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.subtaskInfo;
         }
      }));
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
      return new StructType("com.vmware.appliance.task_info", fields, TaskInfo.class, validators, false, (List)null, fieldNameDetails);
   }
}

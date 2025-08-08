package com.vmware.vcenter.hvc.links.sync;

import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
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

public class ProvidersDefinitions {
   public static final StructType info = infoInit();
   public static final StructType sessionInfo = sessionInfoInit();
   public static final StructType summary = summaryInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return ProvidersDefinitions.summary;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return ProvidersDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __startInput = __startInputInit();
   public static final Type __startOutput = new VoidType();
   public static final OperationDef __startDef = __startDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("last_sync_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("last_sync_time", "lastSyncTime", "getLastSyncTime", "setLastSyncTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("status", new EnumType("com.vmware.vcenter.hvc.links.sync.providers.status", ProvidersTypes.Status.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("polling_interval_in_seconds", new IntegerType());
      details = new StructType.FieldNameDetails("polling_interval_in_seconds", "pollingIntervalInSeconds", "getPollingIntervalInSeconds", "setPollingIntervalInSeconds");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("current_session_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return ProvidersDefinitions.sessionInfo;
         }
      }));
      details = new StructType.FieldNameDetails("current_session_info", "currentSessionInfo", "getCurrentSessionInfo", "setCurrentSessionInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("status_message", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("status_message", "statusMessage", "getStatusMessage", "setStatusMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("FAILED", Arrays.asList(new UnionValidator.FieldData("status_message", false)));
      caseFields.put("SUCCEEDED", Arrays.asList());
      caseFields.put("NO_SYNC_FOUND", Arrays.asList());
      validators.add(new UnionValidator("status", caseFields));
      return new StructType("com.vmware.vcenter.hvc.links.sync.providers.info", fields, ProvidersTypes.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sessionInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("stage", new EnumType("com.vmware.vcenter.hvc.links.sync.providers.session_info.stage", ProvidersTypes.SessionInfo.Stage.class));
      details = new StructType.FieldNameDetails("stage", "stage", "getStage", "setStage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("completed_work", new IntegerType());
      details = new StructType.FieldNameDetails("completed_work", "completedWork", "getCompletedWork", "setCompletedWork");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("total_work", new IntegerType());
      details = new StructType.FieldNameDetails("total_work", "totalWork", "getTotalWork", "setTotalWork");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("completion_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("completion_time", "completionTime", "getCompletionTime", "setCompletionTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("start_time", new DateTimeType());
      details = new StructType.FieldNameDetails("start_time", "startTime", "getStartTime", "setStartTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("exception", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("exception", "exception", "getException", "setException");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("FAILED", Arrays.asList(new UnionValidator.FieldData("completion_time", false), new UnionValidator.FieldData("exception", false)));
      caseFields.put("COMPLETED", Arrays.asList(new UnionValidator.FieldData("completion_time", false)));
      caseFields.put("CHANGE_DETECTION", Arrays.asList());
      caseFields.put("CHANGE_ENUMERATION", Arrays.asList());
      caseFields.put("CHANGE_APPLICATION", Arrays.asList());
      caseFields.put("WAITING", Arrays.asList());
      validators.add(new UnionValidator("stage", caseFields));
      return new StructType("com.vmware.vcenter.hvc.links.sync.providers.session_info", fields, ProvidersTypes.SessionInfo.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("provider", new IdType("com.vmware.vcenter.hvc.links.sync.Providers"));
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.hvc.links.sync.providers.summary", fields, ProvidersTypes.Summary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("link", new IdType("com.vmware.vcenter.hvc.Links"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/hvc/links/{link_id}/sync/providers", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("link_id", "link");
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("link", new IdType("com.vmware.vcenter.hvc.Links"));
      fields.put("provider", new IdType("com.vmware.vcenter.hvc.sync.Providers"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/hvc/links/{link_id}/sync/providers/{provider_id}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("link_id", "link");
      operationDef.registerPathVariable("provider_id", "provider");
      return operationDef;
   }

   private static StructType __startInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("link", new IdType("com.vmware.vcenter.hvc.Links"));
      fields.put("provider", new IdType("com.vmware.vcenter.hvc.sync.Providers"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __startDefInit() {
      OperationDef operationDef = new OperationDef("start", "/hvc/links/{link_id}/sync/providers/{provider_id}?action=start", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("link_id", "link");
      operationDef.registerPathVariable("provider_id", "provider");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef, __getDef, __startDef);
   }
}

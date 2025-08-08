package com.vmware.appliance;

import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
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

public class UpdateDefinitions {
   public static final StructType info = infoInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return UpdateDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __cancelInput = __cancelInputInit();
   public static final Type __cancelOutput = new VoidType();
   public static final OperationDef __cancelDef = __cancelDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("state", new EnumType("com.vmware.appliance.update.state", UpdateTypes.State.class));
      details = new StructType.FieldNameDetails("state", "state", "getState", "setState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("task", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.taskInfo;
         }
      }));
      details = new StructType.FieldNameDetails("task", "task", "getTask", "setTask");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new StringType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("latest_query_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("latest_query_time", "latestQueryTime", "getLatestQueryTime", "setLatestQueryTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("UP_TO_DATE", Arrays.asList());
      caseFields.put("UPDATES_PENDING", Arrays.asList());
      caseFields.put("STAGE_IN_PROGRESS", Arrays.asList());
      caseFields.put("INSTALL_IN_PROGRESS", Arrays.asList());
      caseFields.put("INSTALL_FAILED", Arrays.asList());
      caseFields.put("ROLLBACK_IN_PROGRESS", Arrays.asList());
      validators.add(new UnionValidator("state", caseFields));
      return new StructType("com.vmware.appliance.update.info", fields, UpdateTypes.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/update", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __cancelInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __cancelDefInit() {
      OperationDef operationDef = new OperationDef("cancel", "/appliance/update?action=cancel", "POST", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __cancelDef);
   }
}

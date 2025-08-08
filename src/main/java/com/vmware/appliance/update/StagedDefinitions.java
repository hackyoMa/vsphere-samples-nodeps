package com.vmware.appliance.update;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StagedDefinitions {
   public static final StructType info = infoInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return StagedDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("staging_complete", new BooleanType());
      details = new StructType.FieldNameDetails("staging_complete", "stagingComplete", "getStagingComplete", "setStagingComplete");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new IdType("com.vmware.appliance.update.pending"));
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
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
      return new StructType("com.vmware.appliance.update.staged.info", fields, StagedTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/update/staged", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/appliance/update/staged", "DELETE", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __deleteDef);
   }
}

package com.vmware.appliance.update;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType serviceInfo = serviceInfoInit();
   public static final StructType commonInfo = commonInfoInit();
   public static final StructType summary = summaryInit();

   private static StructType serviceInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("service", new IdType("com.vmware.appliance.service"));
      details = new StructType.FieldNameDetails("service", "service", "getService", "setService");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.update.service_info", fields, ServiceInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType commonInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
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
      return new StructType("com.vmware.appliance.update.common_info", fields, CommonInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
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
      return new StructType("com.vmware.appliance.update.summary", fields, Summary.class, (List)validators, false, (List)null, fieldNameDetails);
   }
}

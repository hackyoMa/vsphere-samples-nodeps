package com.vmware.appliance.recovery;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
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

public class RestoreDefinitions {
   public static final StructType restoreRequest = restoreRequestInit();
   public static final StructType localizableMessage = localizableMessageInit();
   public static final StructType metadata = metadataInit();
   public static final StructType __validateInput = __validateInputInit();
   public static final Type __validateOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return RestoreDefinitions.metadata;
      }
   };
   public static final OperationDef __validateDef = __validateDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType restoreRequestInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("backup_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("backup_password", "backupPassword", "getBackupPassword", "setBackupPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_type", new EnumType("com.vmware.appliance.recovery.restore.location_type", RestoreTypes.LocationType.class));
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
      return new StructType("com.vmware.appliance.recovery.restore.restore_request", fields, RestoreTypes.RestoreRequest.class, (List)validators, false, (List)null, fieldNameDetails);
   }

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
      return new StructType("com.vmware.appliance.recovery.restore.localizable_message", fields, RestoreTypes.LocalizableMessage.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType metadataInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("timestamp", new DateTimeType());
      details = new StructType.FieldNameDetails("timestamp", "timestamp", "getTimestamp", "setTimestamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("parts", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("parts", "parts", "getParts", "setParts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new StringType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("boxname", new StringType());
      details = new StructType.FieldNameDetails("boxname", "boxname", "getBoxname", "setBoxname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_login_required", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("sso_login_required", "ssoLoginRequired", "getSsoLoginRequired", "setSsoLoginRequired");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("comment", new StringType());
      details = new StructType.FieldNameDetails("comment", "comment", "getComment", "setComment");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("applicable", new BooleanType());
      details = new StructType.FieldNameDetails("applicable", "applicable", "getApplicable", "setApplicable");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return RestoreDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.restore.metadata", fields, RestoreTypes.Metadata.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __validateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("piece", new TypeReference<StructType>() {
         public StructType resolve() {
            return RestoreDefinitions.restoreRequest;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __validateDefInit() {
      OperationDef operationDef = new OperationDef("validate", "/appliance/recovery/restore/validate", "POST", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__validateDef);
   }
}

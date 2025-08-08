package com.vmware.appliance.recovery;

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

public class BackupDefinitions {
   public static final StructType localizableMessage = localizableMessageInit();
   public static final StructType returnResult = returnResultInit();
   public static final StructType backupRequest = backupRequestInit();
   public static final StructType __validateInput = __validateInputInit();
   public static final Type __validateOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return BackupDefinitions.returnResult;
      }
   };
   public static final OperationDef __validateDef = __validateDefInit();
   public static final List<OperationDef> __operationDefs;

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
      return new StructType("com.vmware.appliance.recovery.backup.localizable_message", fields, BackupTypes.LocalizableMessage.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType returnResultInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new EnumType("com.vmware.appliance.recovery.backup.return_status", BackupTypes.ReturnStatus.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return BackupDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.return_result", fields, BackupTypes.ReturnResult.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType backupRequestInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("parts", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("parts", "parts", "getParts", "setParts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("backup_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("backup_password", "backupPassword", "getBackupPassword", "setBackupPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_type", new EnumType("com.vmware.appliance.recovery.backup.location_type", BackupTypes.LocationType.class));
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
      fields.put("comment", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("comment", "comment", "getComment", "setComment");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.backup_request", fields, BackupTypes.BackupRequest.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __validateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("piece", new TypeReference<StructType>() {
         public StructType resolve() {
            return BackupDefinitions.backupRequest;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __validateDefInit() {
      OperationDef operationDef = new OperationDef("validate", "/appliance/recovery/backup/validate", "POST", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__validateDef);
   }
}

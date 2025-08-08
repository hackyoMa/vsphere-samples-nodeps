package com.vmware.appliance;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SecretType;
import com.vmware.vapi.bindings.type.StringType;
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

public class LocalAccountsDefinitions {
   public static final StructType info = infoInit();
   public static final StructType config = configInit();
   public static final StructType updateConfig = updateConfigInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return LocalAccountsDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new IdType("com.vmware.appliance.local_accounts"));
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new VoidType();
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __setInput = __setInputInit();
   public static final Type __setOutput = new VoidType();
   public static final OperationDef __setDef = __setDefInit();
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final OperationDef __updateDef = __updateDefInit();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("fullname", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("fullname", "fullname", "getFullname", "setFullname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("email", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("email", "email", "getEmail", "setEmail");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("roles", new ListType(new IdType("com.vmware.appliance.roles")));
      details = new StructType.FieldNameDetails("roles", "roles", "getRoles", "setRoles");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new BooleanType());
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("has_password", new BooleanType());
      details = new StructType.FieldNameDetails("has_password", "hasPassword", "getHasPassword", "setHasPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("last_password_change", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("last_password_change", "lastPasswordChange", "getLastPasswordChange", "setLastPasswordChange");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password_expires_at", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("password_expires_at", "passwordExpiresAt", "getPasswordExpiresAt", "setPasswordExpiresAt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("inactive_at", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("inactive_at", "inactiveAt", "getInactiveAt", "setInactiveAt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("min_days_between_password_change", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("min_days_between_password_change", "minDaysBetweenPasswordChange", "getMinDaysBetweenPasswordChange", "setMinDaysBetweenPasswordChange");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("max_days_between_password_change", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("max_days_between_password_change", "maxDaysBetweenPasswordChange", "getMaxDaysBetweenPasswordChange", "setMaxDaysBetweenPasswordChange");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("warn_days_before_password_expiration", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("warn_days_before_password_expiration", "warnDaysBeforePasswordExpiration", "getWarnDaysBeforePasswordExpiration", "setWarnDaysBeforePasswordExpiration");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.local_accounts.info", fields, LocalAccountsTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType configInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("password", new SecretType());
      details = new StructType.FieldNameDetails("password", "password", "getPassword", "setPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("old_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("old_password", "oldPassword", "getOldPassword", "setOldPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("full_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("full_name", "fullName", "getFullName", "setFullName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("email", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("email", "email", "getEmail", "setEmail");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("roles", new ListType(new IdType("com.vmware.appliance.roles")));
      details = new StructType.FieldNameDetails("roles", "roles", "getRoles", "setRoles");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password_expires", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("password_expires", "passwordExpires", "getPasswordExpires", "setPasswordExpires");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password_expires_at", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("password_expires_at", "passwordExpiresAt", "getPasswordExpiresAt", "setPasswordExpiresAt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("inactive_after_password_expiration", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("inactive_after_password_expiration", "inactiveAfterPasswordExpiration", "getInactiveAfterPasswordExpiration", "setInactiveAfterPasswordExpiration");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("days_after_password_expiration", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("days_after_password_expiration", "daysAfterPasswordExpiration", "getDaysAfterPasswordExpiration", "setDaysAfterPasswordExpiration");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("min_days_between_password_change", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("min_days_between_password_change", "minDaysBetweenPasswordChange", "getMinDaysBetweenPasswordChange", "setMinDaysBetweenPasswordChange");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("max_days_between_password_change", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("max_days_between_password_change", "maxDaysBetweenPasswordChange", "getMaxDaysBetweenPasswordChange", "setMaxDaysBetweenPasswordChange");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("warn_days_before_password_expiration", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("warn_days_before_password_expiration", "warnDaysBeforePasswordExpiration", "getWarnDaysBeforePasswordExpiration", "setWarnDaysBeforePasswordExpiration");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.local_accounts.config", fields, LocalAccountsTypes.Config.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("password", "password", "getPassword", "setPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("old_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("old_password", "oldPassword", "getOldPassword", "setOldPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("full_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("full_name", "fullName", "getFullName", "setFullName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("email", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("email", "email", "getEmail", "setEmail");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("roles", new OptionalType(new ListType(new IdType("com.vmware.appliance.roles"))));
      details = new StructType.FieldNameDetails("roles", "roles", "getRoles", "setRoles");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password_expires", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("password_expires", "passwordExpires", "getPasswordExpires", "setPasswordExpires");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password_expires_at", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("password_expires_at", "passwordExpiresAt", "getPasswordExpiresAt", "setPasswordExpiresAt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("inactive_after_password_expiration", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("inactive_after_password_expiration", "inactiveAfterPasswordExpiration", "getInactiveAfterPasswordExpiration", "setInactiveAfterPasswordExpiration");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("days_after_password_expiration", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("days_after_password_expiration", "daysAfterPasswordExpiration", "getDaysAfterPasswordExpiration", "setDaysAfterPasswordExpiration");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("min_days_between_password_change", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("min_days_between_password_change", "minDaysBetweenPasswordChange", "getMinDaysBetweenPasswordChange", "setMinDaysBetweenPasswordChange");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("max_days_between_password_change", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("max_days_between_password_change", "maxDaysBetweenPasswordChange", "getMaxDaysBetweenPasswordChange", "setMaxDaysBetweenPasswordChange");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("warn_days_before_password_expiration", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("warn_days_before_password_expiration", "warnDaysBeforePasswordExpiration", "getWarnDaysBeforePasswordExpiration", "setWarnDaysBeforePasswordExpiration");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.local_accounts.update_config", fields, LocalAccountsTypes.UpdateConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("username", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/local-accounts/{username}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("username", "username");
      return operationDef;
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/appliance/local-accounts", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("username", new IdType("com.vmware.appliance.local_accounts"));
      fields.put("config", new TypeReference<StructType>() {
         public StructType resolve() {
            return LocalAccountsDefinitions.config;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/appliance/local-accounts/{username}", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("username", "username");
      return operationDef;
   }

   private static StructType __setInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("username", new IdType("com.vmware.appliance.local_accounts"));
      fields.put("config", new TypeReference<StructType>() {
         public StructType resolve() {
            return LocalAccountsDefinitions.config;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __setDefInit() {
      OperationDef operationDef = new OperationDef("set", "/appliance/local-accounts/{username}", "PUT", (String)null, (String)null);
      operationDef.registerPathVariable("username", "username");
      return operationDef;
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("username", new IdType("com.vmware.appliance.local_accounts"));
      fields.put("config", new TypeReference<StructType>() {
         public StructType resolve() {
            return LocalAccountsDefinitions.updateConfig;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/appliance/local-accounts/{username}", "PATCH", (String)null, (String)null);
      operationDef.registerPathVariable("username", "username");
      return operationDef;
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("username", new IdType("com.vmware.appliance.local_accounts"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/appliance/local-accounts/{username}", "DELETE", (String)null, (String)null);
      operationDef.registerPathVariable("username", "username");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __listDef, __createDef, __setDef, __updateDef, __deleteDef);
   }
}

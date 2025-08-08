package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SecretType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType notification = notificationInit();
   public static final StructType notifications = notificationsInit();
   public static final StructType standaloneSpec = standaloneSpecInit();
   public static final StructType standalonePscSpec = standalonePscSpecInit();
   public static final StructType replicatedSpec = replicatedSpecInit();
   public static final StructType replicatedPscSpec = replicatedPscSpecInit();
   public static final StructType remotePscSpec = remotePscSpecInit();
   public static final StructType checkInfo = checkInfoInit();
   public static final StructType historyMigrationSpec = historyMigrationSpecInit();
   public static final StructType locationSpec = locationSpecInit();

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
      return new StructType("com.vmware.vcenter.deployment.notification", fields, Notification.class, (List)validators, false, (List)null, fieldNameDetails);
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
      return new StructType("com.vmware.vcenter.deployment.notifications", fields, Notifications.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType standaloneSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("sso_admin_password", new StringType());
      details = new StructType.FieldNameDetails("sso_admin_password", "ssoAdminPassword", "getSsoAdminPassword", "setSsoAdminPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_domain_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sso_domain_name", "ssoDomainName", "getSsoDomainName", "setSsoDomainName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.standalone_spec", fields, StandaloneSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType standalonePscSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("sso_site_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sso_site_name", "ssoSiteName", "getSsoSiteName", "setSsoSiteName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_admin_password", new StringType());
      details = new StructType.FieldNameDetails("sso_admin_password", "ssoAdminPassword", "getSsoAdminPassword", "setSsoAdminPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_domain_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sso_domain_name", "ssoDomainName", "getSsoDomainName", "setSsoDomainName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.standalone_psc_spec", fields, StandalonePscSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType replicatedSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("partner_hostname", new StringType());
      details = new StructType.FieldNameDetails("partner_hostname", "partnerHostname", "getPartnerHostname", "setPartnerHostname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("https_port", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("https_port", "httpsPort", "getHttpsPort", "setHttpsPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_admin_password", new StringType());
      details = new StructType.FieldNameDetails("sso_admin_password", "ssoAdminPassword", "getSsoAdminPassword", "setSsoAdminPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssl_thumbprint", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ssl_thumbprint", "sslThumbprint", "getSslThumbprint", "setSslThumbprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssl_verify", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("ssl_verify", "sslVerify", "getSslVerify", "setSslVerify");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.replicated_spec", fields, ReplicatedSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType replicatedPscSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("sso_site_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sso_site_name", "ssoSiteName", "getSsoSiteName", "setSsoSiteName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("partner_hostname", new StringType());
      details = new StructType.FieldNameDetails("partner_hostname", "partnerHostname", "getPartnerHostname", "setPartnerHostname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("https_port", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("https_port", "httpsPort", "getHttpsPort", "setHttpsPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_admin_password", new StringType());
      details = new StructType.FieldNameDetails("sso_admin_password", "ssoAdminPassword", "getSsoAdminPassword", "setSsoAdminPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssl_thumbprint", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ssl_thumbprint", "sslThumbprint", "getSslThumbprint", "setSslThumbprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssl_verify", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("ssl_verify", "sslVerify", "getSslVerify", "setSslVerify");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.replicated_psc_spec", fields, ReplicatedPscSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType remotePscSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("psc_hostname", new StringType());
      details = new StructType.FieldNameDetails("psc_hostname", "pscHostname", "getPscHostname", "setPscHostname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("https_port", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("https_port", "httpsPort", "getHttpsPort", "setHttpsPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_admin_password", new StringType());
      details = new StructType.FieldNameDetails("sso_admin_password", "ssoAdminPassword", "getSsoAdminPassword", "setSsoAdminPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssl_thumbprint", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ssl_thumbprint", "sslThumbprint", "getSslThumbprint", "setSslThumbprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssl_verify", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("ssl_verify", "sslVerify", "getSslVerify", "setSslVerify");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.remote_psc_spec", fields, RemotePscSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType checkInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new EnumType("com.vmware.vcenter.deployment.check_status", CheckStatus.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("result", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.notifications;
         }
      }));
      details = new StructType.FieldNameDetails("result", "result", "getResult", "setResult");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.check_info", fields, CheckInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType historyMigrationSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("data_set", new EnumType("com.vmware.vcenter.deployment.history_migration_option", HistoryMigrationOption.class));
      details = new StructType.FieldNameDetails("data_set", "dataSet", "getDataSet", "setDataSet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("defer_import", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("defer_import", "deferImport", "getDeferImport", "setDeferImport");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.history_migration_spec", fields, HistoryMigrationSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType locationSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("hostname", new StringType());
      details = new StructType.FieldNameDetails("hostname", "hostname", "getHostname", "setHostname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("https_port", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("https_port", "httpsPort", "getHttpsPort", "setHttpsPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssl_thumbprint", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ssl_thumbprint", "sslThumbprint", "getSslThumbprint", "setSslThumbprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssl_verify", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("ssl_verify", "sslVerify", "getSslVerify", "setSslVerify");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("username", new StringType());
      details = new StructType.FieldNameDetails("username", "username", "getUsername", "setUsername");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password", new SecretType());
      details = new StructType.FieldNameDetails("password", "password", "getPassword", "setPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.location_spec", fields, LocationSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }
}

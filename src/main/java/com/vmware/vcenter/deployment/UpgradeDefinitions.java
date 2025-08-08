package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.IntegerType;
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

public class UpgradeDefinitions {
   public static final StructType vcsaEmbeddedSpec = vcsaEmbeddedSpecInit();
   public static final StructType pscSpec = pscSpecInit();
   public static final StructType sourceApplianceSpec = sourceApplianceSpecInit();
   public static final StructType upgradeSpec = upgradeSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return UpgradeDefinitions.upgradeSpec;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __checkInput = __checkInputInit();
   public static final Type __checkOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return StructDefinitions.checkInfo;
      }
   };
   public static final OperationDef __checkDef = __checkDefInit();
   public static final StructType __startInput = __startInputInit();
   public static final Type __startOutput = new VoidType();
   public static final OperationDef __startDef = __startDefInit();
   public static final StructType __cancelInput = __cancelInputInit();
   public static final Type __cancelOutput = new VoidType();
   public static final OperationDef __cancelDef = __cancelDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType vcsaEmbeddedSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("ceip_enabled", new BooleanType());
      details = new StructType.FieldNameDetails("ceip_enabled", "ceipEnabled", "getCeipEnabled", "setCeipEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.upgrade.vcsa_embedded_spec", fields, UpgradeTypes.VcsaEmbeddedSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType pscSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("ceip_enabled", new BooleanType());
      details = new StructType.FieldNameDetails("ceip_enabled", "ceipEnabled", "getCeipEnabled", "setCeipEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.upgrade.psc_spec", fields, UpgradeTypes.PscSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sourceApplianceSpecInit() {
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
      fields.put("sso_admin_username", new StringType());
      details = new StructType.FieldNameDetails("sso_admin_username", "ssoAdminUsername", "getSsoAdminUsername", "setSsoAdminUsername");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_admin_password", new SecretType());
      details = new StructType.FieldNameDetails("sso_admin_password", "ssoAdminPassword", "getSsoAdminPassword", "setSsoAdminPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("root_password", new SecretType());
      details = new StructType.FieldNameDetails("root_password", "rootPassword", "getRootPassword", "setRootPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssh_verify", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("ssh_verify", "sshVerify", "getSshVerify", "setSshVerify");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssh_thumbprint", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ssh_thumbprint", "sshThumbprint", "getSshThumbprint", "setSshThumbprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.upgrade.source_appliance_spec", fields, UpgradeTypes.SourceApplianceSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType upgradeSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("source_appliance", new TypeReference<StructType>() {
         public StructType resolve() {
            return UpgradeDefinitions.sourceApplianceSpec;
         }
      });
      details = new StructType.FieldNameDetails("source_appliance", "sourceAppliance", "getSourceAppliance", "setSourceAppliance");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("source_location", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.locationSpec;
         }
      });
      details = new StructType.FieldNameDetails("source_location", "sourceLocation", "getSourceLocation", "setSourceLocation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("history", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.historyMigrationSpec;
         }
      }));
      details = new StructType.FieldNameDetails("history", "history", "getHistory", "setHistory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vcsa_embedded", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return UpgradeDefinitions.vcsaEmbeddedSpec;
         }
      }));
      details = new StructType.FieldNameDetails("vcsa_embedded", "vcsaEmbedded", "getVcsaEmbedded", "setVcsaEmbedded");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("psc", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return UpgradeDefinitions.pscSpec;
         }
      }));
      details = new StructType.FieldNameDetails("psc", "psc", "getPsc", "setPsc");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("auto_answer", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("auto_answer", "autoAnswer", "getAutoAnswer", "setAutoAnswer");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.upgrade.upgrade_spec", fields, UpgradeTypes.UpgradeSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/deployment/upgrade", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __checkInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return UpgradeDefinitions.upgradeSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __checkDefInit() {
      OperationDef operationDef = new OperationDef("check", "/vcenter/deployment/upgrade?action=check", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __startInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return UpgradeDefinitions.upgradeSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __startDefInit() {
      OperationDef operationDef = new OperationDef("start", "/vcenter/deployment/upgrade?action=start", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __cancelInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __cancelDefInit() {
      OperationDef operationDef = new OperationDef("cancel", "/vcenter/deployment/upgrade?action=cancel", "POST", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __checkDef, __startDef, __cancelDef);
   }
}

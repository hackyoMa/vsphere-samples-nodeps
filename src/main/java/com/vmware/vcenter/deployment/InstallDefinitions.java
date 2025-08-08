package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.OptionalType;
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

public class InstallDefinitions {
   public static final StructType vcsaEmbeddedSpec = vcsaEmbeddedSpecInit();
   public static final StructType pscSpec = pscSpecInit();
   public static final StructType installSpec = installSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return InstallDefinitions.installSpec;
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
      fields.put("standalone", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.standaloneSpec;
         }
      }));
      details = new StructType.FieldNameDetails("standalone", "standalone", "getStandalone", "setStandalone");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("replicated", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.replicatedSpec;
         }
      }));
      details = new StructType.FieldNameDetails("replicated", "replicated", "getReplicated", "setReplicated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ceip_enabled", new BooleanType());
      details = new StructType.FieldNameDetails("ceip_enabled", "ceipEnabled", "getCeipEnabled", "setCeipEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.install.vcsa_embedded_spec", fields, InstallTypes.VcsaEmbeddedSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType pscSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("standalone", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.standalonePscSpec;
         }
      }));
      details = new StructType.FieldNameDetails("standalone", "standalone", "getStandalone", "setStandalone");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("replicated", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.replicatedPscSpec;
         }
      }));
      details = new StructType.FieldNameDetails("replicated", "replicated", "getReplicated", "setReplicated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ceip_enabled", new BooleanType());
      details = new StructType.FieldNameDetails("ceip_enabled", "ceipEnabled", "getCeipEnabled", "setCeipEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.install.psc_spec", fields, InstallTypes.PscSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType installSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vcsa_embedded", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return InstallDefinitions.vcsaEmbeddedSpec;
         }
      }));
      details = new StructType.FieldNameDetails("vcsa_embedded", "vcsaEmbedded", "getVcsaEmbedded", "setVcsaEmbedded");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("psc", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return InstallDefinitions.pscSpec;
         }
      }));
      details = new StructType.FieldNameDetails("psc", "psc", "getPsc", "setPsc");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vcsa_external", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.remotePscSpec;
         }
      }));
      details = new StructType.FieldNameDetails("vcsa_external", "vcsaExternal", "getVcsaExternal", "setVcsaExternal");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("auto_answer", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("auto_answer", "autoAnswer", "getAutoAnswer", "setAutoAnswer");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.install.install_spec", fields, InstallTypes.InstallSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/deployment/install", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __checkInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return InstallDefinitions.installSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __checkDefInit() {
      OperationDef operationDef = new OperationDef("check", "/vcenter/deployment/install?action=check", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __startInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return InstallDefinitions.installSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __startDefInit() {
      OperationDef operationDef = new OperationDef("start", "/vcenter/deployment/install?action=start", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __cancelInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __cancelDefInit() {
      OperationDef operationDef = new OperationDef("cancel", "/vcenter/deployment/install?action=cancel", "POST", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __checkDef, __startDef, __cancelDef);
   }
}

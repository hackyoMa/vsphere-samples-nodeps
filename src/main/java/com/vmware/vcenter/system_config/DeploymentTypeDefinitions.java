package com.vmware.vcenter.system_config;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vcenter.deployment.ApplianceType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DeploymentTypeDefinitions {
   public static final StructType info = infoInit();
   public static final StructType reconfigureSpec = reconfigureSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return DeploymentTypeDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __reconfigureInput = __reconfigureInputInit();
   public static final Type __reconfigureOutput = new VoidType();
   public static final OperationDef __reconfigureDef = __reconfigureDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.deployment.appliance_type", ApplianceType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.system_config.deployment_type.info", fields, DeploymentTypeTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType reconfigureSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.deployment.appliance_type", ApplianceType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("remote_psc", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vcenter.deployment.StructDefinitions.remotePscSpec;
         }
      }));
      details = new StructType.FieldNameDetails("remote_psc", "remotePsc", "getRemotePsc", "setRemotePsc");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.system_config.deployment_type.reconfigure_spec", fields, DeploymentTypeTypes.ReconfigureSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/system-config/deployment-type", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __reconfigureInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return DeploymentTypeDefinitions.reconfigureSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __reconfigureDefInit() {
      OperationDef operationDef = new OperationDef("reconfigure", "/vcenter/system-config/deployment-type", "POST", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __reconfigureDef);
   }
}

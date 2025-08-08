package com.vmware.vmc.orgs.sddcs.networks.edges.firewall.config;

import com.vmware.vapi.bindings.type.IntegerType;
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
import java.util.List;
import java.util.Map;

public class RulesDefinitions {
   public static final StructType __addInput = __addInputInit();
   public static final Type __addOutput = new VoidType();
   public static final OperationDef __addDef = __addDefInit();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.nsxfirewallrule;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final OperationDef __updateDef = __updateDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __addInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("sddc", new StringType());
      fields.put("edge_id", new StringType());
      fields.put("firewall_rules", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vmc.model.StructDefinitions.firewallRules;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __addDefInit() {
      OperationDef operationDef = new OperationDef("add", "/vmc/api/orgs/{org}/sddcs/{sddc}/networks/4.0/edges/{edgeId}/firewall/config/rules", "POST", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerPathVariable("sddc", "sddc");
      operationDef.registerPathVariable("edgeId", "edge_id");
      operationDef.registerRequestBody("firewall_rules");
      return operationDef;
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("sddc", new StringType());
      fields.put("edge_id", new StringType());
      fields.put("rule_id", new IntegerType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/vmc/api/orgs/{org}/sddcs/{sddc}/networks/4.0/edges/{edgeId}/firewall/config/rules/{ruleId}", "DELETE", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerPathVariable("sddc", "sddc");
      operationDef.registerPathVariable("edgeId", "edge_id");
      operationDef.registerPathVariable("ruleId", "rule_id");
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("sddc", new StringType());
      fields.put("edge_id", new StringType());
      fields.put("rule_id", new IntegerType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vmc/api/orgs/{org}/sddcs/{sddc}/networks/4.0/edges/{edgeId}/firewall/config/rules/{ruleId}", "GET", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerPathVariable("sddc", "sddc");
      operationDef.registerPathVariable("edgeId", "edge_id");
      operationDef.registerPathVariable("ruleId", "rule_id");
      return operationDef;
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("sddc", new StringType());
      fields.put("edge_id", new StringType());
      fields.put("rule_id", new IntegerType());
      fields.put("nsxfirewallrule", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vmc.model.StructDefinitions.nsxfirewallrule;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/vmc/api/orgs/{org}/sddcs/{sddc}/networks/4.0/edges/{edgeId}/firewall/config/rules/{ruleId}", "PUT", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerPathVariable("sddc", "sddc");
      operationDef.registerPathVariable("edgeId", "edge_id");
      operationDef.registerPathVariable("ruleId", "rule_id");
      operationDef.registerRequestBody("nsxfirewallrule");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__addDef, __deleteDef, __getDef, __updateDef);
   }
}

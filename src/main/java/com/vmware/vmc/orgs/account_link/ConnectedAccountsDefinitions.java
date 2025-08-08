package com.vmware.vmc.orgs.account_link;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConnectedAccountsDefinitions {
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.awsCustomerConnectedAccount;
      }
   };
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.awsCustomerConnectedAccount;
      }
   });
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("linked_account_path_id", new StringType());
      fields.put("force_even_when_sddc_present", new OptionalType(new BooleanType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/vmc/api/orgs/{org}/account-link/connected-accounts/{linkedAccountPathId}", "DELETE", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerPathVariable("linkedAccountPathId", "linked_account_path_id");
      operationDef.registerRequestParam("forceEvenWhenSddcPresent", "force_even_when_sddc_present");
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vmc/api/orgs/{org}/account-link/connected-accounts", "GET", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__deleteDef, __getDef);
   }
}

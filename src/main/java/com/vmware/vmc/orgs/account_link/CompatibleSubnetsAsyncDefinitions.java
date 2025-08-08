package com.vmware.vmc.orgs.account_link;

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

public class CompatibleSubnetsAsyncDefinitions {
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.task;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __postInput = __postInputInit();
   public static final Type __postOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.task;
      }
   };
   public static final OperationDef __postDef = __postDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("linked_account_id", new OptionalType(new StringType()));
      fields.put("region", new OptionalType(new StringType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vmc/api/orgs/{org}/account-link/compatible-subnets-async", "GET", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerRequestParam("linkedAccountId", "linked_account_id");
      operationDef.registerRequestParam("region", "region");
      return operationDef;
   }

   private static StructType __postInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("aws_subnet", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vmc.model.StructDefinitions.awsSubnet;
         }
      });
      fields.put("org", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __postDefInit() {
      OperationDef operationDef = new OperationDef("post", "/vmc/api/orgs/{org}/account-link/compatible-subnets-async", "POST", "application/json", "application/json");
      operationDef.registerRequestBody("aws_subnet");
      operationDef.registerPathVariable("org", "org");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __postDef);
   }
}

package com.vmware.vmc.orgs;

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

public class SubscriptionsDefinitions {
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.task;
      }
   };
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.task;
      }
   };
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.subscriptionDetails;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __get0Input = __get0InputInit();
   public static final Type __get0Output = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.subscriptionDetails;
      }
   });
   public static final OperationDef __get0Def = __get0DefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("subscription_request", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vmc.model.StructDefinitions.subscriptionRequest;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/vmc/api/orgs/{org}/subscriptions", "POST", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerRequestBody("subscription_request");
      return operationDef;
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("subscription", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/vmc/api/orgs/{org}/subscriptions/{subscription}", "DELETE", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerPathVariable("subscription", "subscription");
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("subscription", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vmc/api/orgs/{org}/subscriptions/{subscription}", "GET", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerPathVariable("subscription", "subscription");
      return operationDef;
   }

   private static StructType __get0InputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("offer_type", new OptionalType(new StringType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __get0DefInit() {
      OperationDef operationDef = new OperationDef("get_0", "/vmc/api/orgs/{org}/subscriptions", "GET", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerRequestParam("offer_type", "offer_type");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__createDef, __deleteDef, __getDef, __get0Def);
   }
}

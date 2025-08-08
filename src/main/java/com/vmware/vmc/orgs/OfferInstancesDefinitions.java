package com.vmware.vmc.orgs;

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

public class OfferInstancesDefinitions {
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.offerInstancesHolder;
      }
   };
   public static final OperationDef __listDef = __listDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("region", new StringType());
      fields.put("product_type", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/vmc/api/orgs/{org}/offer-instances", "GET", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerRequestParam("region", "region");
      operationDef.registerRequestParam("product_type", "product_type");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef);
   }
}

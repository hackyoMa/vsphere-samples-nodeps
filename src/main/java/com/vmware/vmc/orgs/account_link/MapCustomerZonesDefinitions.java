package com.vmware.vmc.orgs.account_link;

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

public class MapCustomerZonesDefinitions {
   public static final StructType __postInput = __postInputInit();
   public static final Type __postOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.task;
      }
   };
   public static final OperationDef __postDef = __postDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __postInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("map_zones_request", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vmc.model.StructDefinitions.mapZonesRequest;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __postDefInit() {
      OperationDef operationDef = new OperationDef("post", "/vmc/api/orgs/{org}/account-link/map-customer-zones", "POST", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerRequestBody("map_zones_request");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__postDef);
   }
}

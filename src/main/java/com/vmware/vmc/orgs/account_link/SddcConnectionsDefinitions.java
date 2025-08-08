package com.vmware.vmc.orgs.account_link;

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

public class SddcConnectionsDefinitions {
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.awsSddcConnection;
      }
   });
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("sddc", new OptionalType(new StringType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vmc/api/orgs/{org}/account-link/sddc-connections", "GET", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerRequestParam("sddc", "sddc");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef);
   }
}

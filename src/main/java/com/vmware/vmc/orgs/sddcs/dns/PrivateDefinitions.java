package com.vmware.vmc.orgs.sddcs.dns;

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

public class PrivateDefinitions {
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.task;
      }
   };
   public static final OperationDef __updateDef = __updateDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("sddc", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/vmc/api/orgs/{org}/sddcs/{sddc}/dns/private", "PUT", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerPathVariable("sddc", "sddc");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__updateDef);
   }
}

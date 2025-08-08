package com.vmware.vcenter.deployment.install.psc;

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

public class StandaloneDefinitions {
   public static final StructType __checkInput = __checkInputInit();
   public static final Type __checkOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vcenter.deployment.StructDefinitions.checkInfo;
      }
   };
   public static final OperationDef __checkDef = __checkDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __checkInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vcenter.deployment.StructDefinitions.standalonePscSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __checkDefInit() {
      OperationDef operationDef = new OperationDef("check", "/vcenter/deployment/install/psc/standalone?action=check", "POST", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__checkDef);
   }
}

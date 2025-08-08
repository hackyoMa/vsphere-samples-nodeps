package com.vmware.content;

import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConfigurationDefinitions {
   public static final StructType __updateInput = __updateInputInit();
   public static final com.vmware.vapi.bindings.type.Type __updateOutput = new VoidType();
   public static final StructType __getInput = __getInputInit();
   public static final com.vmware.vapi.bindings.type.Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return StructDefinitions.configurationModel;
      }
   };

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      fields.put("model", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.configurationModel;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}

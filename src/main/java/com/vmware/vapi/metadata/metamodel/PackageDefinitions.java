package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PackageDefinitions {
   public static final StructType __listInput = __listInputInit();
   public static final com.vmware.vapi.bindings.type.Type __listOutput = new ListType(new IdType("com.vmware.vapi.package"));
   public static final StructType __getInput = __getInputInit();
   public static final com.vmware.vapi.bindings.type.Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return StructDefinitions.packageInfo;
      }
   };

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      fields.put("package_id", new IdType("com.vmware.vapi.package"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}

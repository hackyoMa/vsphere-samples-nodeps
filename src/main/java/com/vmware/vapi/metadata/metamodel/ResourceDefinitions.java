package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.SetType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ResourceDefinitions {
   public static final StructType __listInput = __listInputInit();
   public static final com.vmware.vapi.bindings.type.Type __listOutput = new SetType(new IdType("com.vmware.vapi.resource"));

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}

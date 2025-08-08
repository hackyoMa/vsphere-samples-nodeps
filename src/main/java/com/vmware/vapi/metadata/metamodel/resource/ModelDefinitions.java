package com.vmware.vapi.metadata.metamodel.resource;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.SetType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ModelDefinitions {
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new SetType(new IdType("com.vmware.vapi.structure"));

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("resource_id", new IdType("com.vmware.vapi.resource"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}

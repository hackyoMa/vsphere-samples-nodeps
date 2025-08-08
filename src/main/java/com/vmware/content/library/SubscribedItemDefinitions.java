package com.vmware.content.library;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SubscribedItemDefinitions {
   public static final StructType __evictInput = __evictInputInit();
   public static final Type __evictOutput = new VoidType();
   public static final StructType __syncInput = __syncInputInit();
   public static final Type __syncOutput = new VoidType();

   private static StructType __evictInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("library_item_id", new IdType("com.vmware.content.library.Item"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __syncInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("library_item_id", new IdType("com.vmware.content.library.Item"));
      fields.put("force_sync_content", new BooleanType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}

package com.vmware.vcenter.hvc.links;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SyncDefinitions {
   public static final StructType __resetInput = __resetInputInit();
   public static final Type __resetOutput = new VoidType();
   public static final OperationDef __resetDef = __resetDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __resetInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("link", new IdType("com.vmware.vcenter.hvc.Links"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __resetDefInit() {
      OperationDef operationDef = new OperationDef("reset", "/hvc/links/{link_id}/sync?action=reset", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("link_id", "link");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__resetDef);
   }
}

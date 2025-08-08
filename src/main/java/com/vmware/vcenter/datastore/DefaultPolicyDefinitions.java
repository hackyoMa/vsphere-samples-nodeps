package com.vmware.vcenter.datastore;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DefaultPolicyDefinitions {
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new OptionalType(new IdType("com.vmware.vcenter.StoragePolicy"));
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("datastore", new IdType("Datastore"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/datastore/{datastore}/default-policy", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("datastore", "datastore");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef);
   }
}

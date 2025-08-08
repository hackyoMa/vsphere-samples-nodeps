package com.vmware.vcenter.hvc.management;

import com.vmware.vapi.bindings.type.SetType;
import com.vmware.vapi.bindings.type.StringType;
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

public class AdministratorsDefinitions {
   public static final StructType __addInput = __addInputInit();
   public static final Type __addOutput = new VoidType();
   public static final OperationDef __addDef = __addDefInit();
   public static final StructType __removeInput = __removeInputInit();
   public static final Type __removeOutput = new VoidType();
   public static final OperationDef __removeDef = __removeDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new SetType(new StringType());
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __addInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("group_name", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __addDefInit() {
      OperationDef operationDef = new OperationDef("add", "/hvc/management/administrators", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __removeInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("group_name", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __removeDefInit() {
      OperationDef operationDef = new OperationDef("remove", "/hvc/management/administrators", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/hvc/management/administrators", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__addDef, __removeDef, __getDef);
   }
}

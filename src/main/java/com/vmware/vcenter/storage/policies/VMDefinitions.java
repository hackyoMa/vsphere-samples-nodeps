package com.vmware.vcenter.storage.policies;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class VMDefinitions {
   public static final StructType info = infoInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new MapType(new IdType("VirtualMachine"), new TypeReference<StructType>() {
      public StructType resolve() {
         return VMDefinitions.info;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vm_home", new BooleanType());
      details = new StructType.FieldNameDetails("vm_home", "vmHome", "getVmHome", "setVmHome");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disks", new ListType(new IdType("com.vmware.vcenter.vm.hardware.Disk")));
      details = new StructType.FieldNameDetails("disks", "disks", "getDisks", "setDisks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.storage.policies.VM.info", fields, VMTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("policy", new IdType("com.vmware.vcenter.StoragePolicy"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/vcenter/storage/policies/{policy}/vm", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("policy", "policy");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef);
   }
}

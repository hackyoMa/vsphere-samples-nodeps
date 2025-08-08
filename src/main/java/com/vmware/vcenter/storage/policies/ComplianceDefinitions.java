package com.vmware.vcenter.storage.policies;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SetType;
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

public class ComplianceDefinitions {
   public static final StructType summary = summaryInit();
   public static final StructType filterSpec = filterSpecInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return ComplianceDefinitions.summary;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      details = new StructType.FieldNameDetails("vm", "vm", "getVm", "setVm");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vm_home", new OptionalType(new EnumType("com.vmware.vcenter.storage.policies.compliance.status", ComplianceTypes.Status.class)));
      details = new StructType.FieldNameDetails("vm_home", "vmHome", "getVmHome", "setVmHome");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disks", new OptionalType(new MapType(new IdType("com.vmware.vcenter.vm.hardware.Disk"), new EnumType("com.vmware.vcenter.storage.policies.compliance.status", ComplianceTypes.Status.class))));
      details = new StructType.FieldNameDetails("disks", "disks", "getDisks", "setDisks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.storage.policies.compliance.summary", fields, ComplianceTypes.Summary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType filterSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new SetType(new EnumType("com.vmware.vcenter.storage.policies.compliance.status", ComplianceTypes.Status.class)));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.storage.policies.compliance.filter_spec", fields, ComplianceTypes.FilterSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("filter", new TypeReference<StructType>() {
         public StructType resolve() {
            return ComplianceDefinitions.filterSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/vcenter/storage/policies/entities/compliance", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef);
   }
}

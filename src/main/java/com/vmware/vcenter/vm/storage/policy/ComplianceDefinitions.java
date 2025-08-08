package com.vmware.vcenter.vm.storage.policy;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DateTimeType;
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
   public static final StructType vmComplianceInfo = vmComplianceInfoInit();
   public static final StructType info = infoInit();
   public static final StructType checkSpec = checkSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new OptionalType(new TypeReference<StructType>() {
      public StructType resolve() {
         return ComplianceDefinitions.info;
      }
   });
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __checkInput = __checkInputInit();
   public static final Type __checkOutput = new OptionalType(new TypeReference<StructType>() {
      public StructType resolve() {
         return ComplianceDefinitions.info;
      }
   });
   public static final OperationDef __checkDef = __checkDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType vmComplianceInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new EnumType("com.vmware.vcenter.vm.storage.policy.compliance.status", ComplianceTypes.Status.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("check_time", new DateTimeType());
      details = new StructType.FieldNameDetails("check_time", "checkTime", "getCheckTime", "setCheckTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("policy", new OptionalType(new IdType("com.vmware.vcenter.StoragePolicy")));
      details = new StructType.FieldNameDetails("policy", "policy", "getPolicy", "setPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("failure_cause", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("failure_cause", "failureCause", "getFailureCause", "setFailureCause");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.storage.policy.compliance.vm_compliance_info", fields, ComplianceTypes.VmComplianceInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("overall_compliance", new EnumType("com.vmware.vcenter.vm.storage.policy.compliance.status", ComplianceTypes.Status.class));
      details = new StructType.FieldNameDetails("overall_compliance", "overallCompliance", "getOverallCompliance", "setOverallCompliance");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vm_home", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return ComplianceDefinitions.vmComplianceInfo;
         }
      }));
      details = new StructType.FieldNameDetails("vm_home", "vmHome", "getVmHome", "setVmHome");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disks", new MapType(new IdType("com.vmware.vcenter.vm.hardware.Disk"), new TypeReference<StructType>() {
         public StructType resolve() {
            return ComplianceDefinitions.vmComplianceInfo;
         }
      }));
      details = new StructType.FieldNameDetails("disks", "disks", "getDisks", "setDisks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.storage.policy.compliance.info", fields, ComplianceTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType checkSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vm_home", new BooleanType());
      details = new StructType.FieldNameDetails("vm_home", "vmHome", "getVmHome", "setVmHome");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disks", new OptionalType(new SetType(new IdType("com.vmware.vcenter.vm.hardware.Disk"))));
      details = new StructType.FieldNameDetails("disks", "disks", "getDisks", "setDisks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.storage.policy.compliance.check_spec", fields, ComplianceTypes.CheckSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/storage/policy/compliance", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __checkInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("check_spec", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return ComplianceDefinitions.checkSpec;
         }
      }));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __checkDefInit() {
      OperationDef operationDef = new OperationDef("check", "/vcenter/vm/{vm}/storage/policy/compliance", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __checkDef);
   }
}

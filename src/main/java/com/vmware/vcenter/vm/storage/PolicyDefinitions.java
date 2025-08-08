package com.vmware.vcenter.vm.storage;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PolicyDefinitions {
   public static final StructType vmHomePolicySpec = vmHomePolicySpecInit();
   public static final StructType diskPolicySpec = diskPolicySpecInit();
   public static final StructType updateSpec = updateSpecInit();
   public static final StructType info = infoInit();
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final OperationDef __updateDef = __updateDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return PolicyDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType vmHomePolicySpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm.storage.policy.vm_home_policy_spec.policy_type", PolicyTypes.VmHomePolicySpec.PolicyType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("policy", new OptionalType(new IdType("com.vmware.vcenter.StoragePolicy")));
      details = new StructType.FieldNameDetails("policy", "policy", "getPolicy", "setPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("USE_SPECIFIED_POLICY", Arrays.asList(new UnionValidator.FieldData("policy", false)));
      caseFields.put("USE_DEFAULT_POLICY", Arrays.asList());
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.storage.policy.vm_home_policy_spec", fields, PolicyTypes.VmHomePolicySpec.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType diskPolicySpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm.storage.policy.disk_policy_spec.policy_type", PolicyTypes.DiskPolicySpec.PolicyType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("policy", new OptionalType(new IdType("com.vmware.vcenter.StoragePolicy")));
      details = new StructType.FieldNameDetails("policy", "policy", "getPolicy", "setPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("USE_SPECIFIED_POLICY", Arrays.asList(new UnionValidator.FieldData("policy", false)));
      caseFields.put("USE_DEFAULT_POLICY", Arrays.asList());
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.storage.policy.disk_policy_spec", fields, PolicyTypes.DiskPolicySpec.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vm_home", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return PolicyDefinitions.vmHomePolicySpec;
         }
      }));
      details = new StructType.FieldNameDetails("vm_home", "vmHome", "getVmHome", "setVmHome");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disks", new OptionalType(new MapType(new IdType("com.vmware.vcenter.vm.hardware.Disk"), new TypeReference<StructType>() {
         public StructType resolve() {
            return PolicyDefinitions.diskPolicySpec;
         }
      })));
      details = new StructType.FieldNameDetails("disks", "disks", "getDisks", "setDisks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.storage.policy.update_spec", fields, PolicyTypes.UpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vm_home", new OptionalType(new IdType("com.vmware.vcenter.StoragePolicy")));
      details = new StructType.FieldNameDetails("vm_home", "vmHome", "getVmHome", "setVmHome");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disks", new MapType(new IdType("com.vmware.vcenter.vm.hardware.Disk"), new StringType()));
      details = new StructType.FieldNameDetails("disks", "disks", "getDisks", "setDisks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.storage.policy.info", fields, PolicyTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return PolicyDefinitions.updateSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/vcenter/vm/{vm}/storage/policy", "PATCH", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/storage/policy", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__updateDef, __getDef);
   }
}

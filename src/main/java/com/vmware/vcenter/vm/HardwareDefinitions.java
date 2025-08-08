package com.vmware.vcenter.vm;

import com.vmware.vapi.bindings.type.AnyErrorType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.OptionalType;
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

public class HardwareDefinitions {
   public static final StructType info = infoInit();
   public static final StructType updateSpec = updateSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return HardwareDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final OperationDef __updateDef = __updateDefInit();
   public static final StructType __upgradeInput = __upgradeInputInit();
   public static final Type __upgradeOutput = new VoidType();
   public static final OperationDef __upgradeDef = __upgradeDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("version", new EnumType("com.vmware.vcenter.vm.hardware.version", HardwareTypes.Version.class));
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("upgrade_policy", new EnumType("com.vmware.vcenter.vm.hardware.upgrade_policy", HardwareTypes.UpgradePolicy.class));
      details = new StructType.FieldNameDetails("upgrade_policy", "upgradePolicy", "getUpgradePolicy", "setUpgradePolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("upgrade_version", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.version", HardwareTypes.Version.class)));
      details = new StructType.FieldNameDetails("upgrade_version", "upgradeVersion", "getUpgradeVersion", "setUpgradeVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("upgrade_status", new EnumType("com.vmware.vcenter.vm.hardware.upgrade_status", HardwareTypes.UpgradeStatus.class));
      details = new StructType.FieldNameDetails("upgrade_status", "upgradeStatus", "getUpgradeStatus", "setUpgradeStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("upgrade_error", new OptionalType(new AnyErrorType()));
      details = new StructType.FieldNameDetails("upgrade_error", "upgradeError", "getUpgradeError", "setUpgradeError");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(2);
      caseFields = new HashMap();
      caseFields.put("AFTER_CLEAN_SHUTDOWN", Arrays.asList(new UnionValidator.FieldData("upgrade_version", false)));
      caseFields.put("ALWAYS", Arrays.asList(new UnionValidator.FieldData("upgrade_version", false)));
      caseFields.put("NEVER", Arrays.asList());
      validators.add(new UnionValidator("upgrade_policy", caseFields));
      caseFields = new HashMap();
      caseFields.put("FAILED", Arrays.asList(new UnionValidator.FieldData("upgrade_error", false)));
      caseFields.put("NONE", Arrays.asList());
      caseFields.put("PENDING", Arrays.asList());
      caseFields.put("SUCCESS", Arrays.asList());
      validators.add(new UnionValidator("upgrade_status", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.info", fields, HardwareTypes.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("upgrade_policy", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.upgrade_policy", HardwareTypes.UpgradePolicy.class)));
      details = new StructType.FieldNameDetails("upgrade_policy", "upgradePolicy", "getUpgradePolicy", "setUpgradePolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("upgrade_version", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.version", HardwareTypes.Version.class)));
      details = new StructType.FieldNameDetails("upgrade_version", "upgradeVersion", "getUpgradeVersion", "setUpgradeVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("AFTER_CLEAN_SHUTDOWN", Arrays.asList(new UnionValidator.FieldData("upgrade_version", true)));
      caseFields.put("ALWAYS", Arrays.asList(new UnionValidator.FieldData("upgrade_version", true)));
      caseFields.put("NEVER", Arrays.asList());
      validators.add(new UnionValidator("upgrade_policy", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.update_spec", fields, HardwareTypes.UpdateSpec.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/hardware", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return HardwareDefinitions.updateSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/vcenter/vm/{vm}/hardware", "PATCH", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __upgradeInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("version", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.version", HardwareTypes.Version.class)));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __upgradeDefInit() {
      OperationDef operationDef = new OperationDef("upgrade", "/vcenter/vm/{vm}/hardware/action/upgrade", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __updateDef, __upgradeDef);
   }
}

package com.vmware.vcenter.vm.hardware;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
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

public class BootDefinitions {
   public static final StructType info = infoInit();
   public static final StructType createSpec = createSpecInit();
   public static final StructType updateSpec = updateSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return BootDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final OperationDef __updateDef = __updateDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vcenter.vm.hardware.boot.type", BootTypes.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("efi_legacy_boot", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("efi_legacy_boot", "efiLegacyBoot", "getEfiLegacyBoot", "setEfiLegacyBoot");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("network_protocol", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.boot.network_protocol", BootTypes.NetworkProtocol.class)));
      details = new StructType.FieldNameDetails("network_protocol", "networkProtocol", "getNetworkProtocol", "setNetworkProtocol");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("delay", new IntegerType());
      details = new StructType.FieldNameDetails("delay", "delay", "getDelay", "setDelay");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("retry", new BooleanType());
      details = new StructType.FieldNameDetails("retry", "retry", "getRetry", "setRetry");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("retry_delay", new IntegerType());
      details = new StructType.FieldNameDetails("retry_delay", "retryDelay", "getRetryDelay", "setRetryDelay");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enter_setup_mode", new BooleanType());
      details = new StructType.FieldNameDetails("enter_setup_mode", "enterSetupMode", "getEnterSetupMode", "setEnterSetupMode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("EFI", Arrays.asList(new UnionValidator.FieldData("efi_legacy_boot", false), new UnionValidator.FieldData("network_protocol", false)));
      caseFields.put("BIOS", Arrays.asList());
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.boot.info", fields, BootTypes.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.boot.type", BootTypes.Type.class)));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("efi_legacy_boot", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("efi_legacy_boot", "efiLegacyBoot", "getEfiLegacyBoot", "setEfiLegacyBoot");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("network_protocol", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.boot.network_protocol", BootTypes.NetworkProtocol.class)));
      details = new StructType.FieldNameDetails("network_protocol", "networkProtocol", "getNetworkProtocol", "setNetworkProtocol");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("delay", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("delay", "delay", "getDelay", "setDelay");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("retry", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("retry", "retry", "getRetry", "setRetry");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("retry_delay", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("retry_delay", "retryDelay", "getRetryDelay", "setRetryDelay");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enter_setup_mode", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enter_setup_mode", "enterSetupMode", "getEnterSetupMode", "setEnterSetupMode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("EFI", Arrays.asList(new UnionValidator.FieldData("efi_legacy_boot", true), new UnionValidator.FieldData("network_protocol", true)));
      caseFields.put("BIOS", Arrays.asList());
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.boot.create_spec", fields, BootTypes.CreateSpec.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.boot.type", BootTypes.Type.class)));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("efi_legacy_boot", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("efi_legacy_boot", "efiLegacyBoot", "getEfiLegacyBoot", "setEfiLegacyBoot");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("network_protocol", new OptionalType(new EnumType("com.vmware.vcenter.vm.hardware.boot.network_protocol", BootTypes.NetworkProtocol.class)));
      details = new StructType.FieldNameDetails("network_protocol", "networkProtocol", "getNetworkProtocol", "setNetworkProtocol");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("delay", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("delay", "delay", "getDelay", "setDelay");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("retry", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("retry", "retry", "getRetry", "setRetry");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("retry_delay", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("retry_delay", "retryDelay", "getRetryDelay", "setRetryDelay");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enter_setup_mode", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enter_setup_mode", "enterSetupMode", "getEnterSetupMode", "setEnterSetupMode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("EFI", Arrays.asList(new UnionValidator.FieldData("efi_legacy_boot", true), new UnionValidator.FieldData("network_protocol", true)));
      caseFields.put("BIOS", Arrays.asList());
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vcenter.vm.hardware.boot.update_spec", fields, BootTypes.UpdateSpec.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/hardware/boot", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return BootDefinitions.updateSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/vcenter/vm/{vm}/hardware/boot", "PATCH", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __updateDef);
   }
}

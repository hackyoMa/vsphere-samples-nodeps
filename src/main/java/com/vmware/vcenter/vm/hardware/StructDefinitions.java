package com.vmware.vcenter.vm.hardware;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType ideAddressInfo = ideAddressInfoInit();
   public static final StructType scsiAddressInfo = scsiAddressInfoInit();
   public static final StructType sataAddressInfo = sataAddressInfoInit();
   public static final StructType ideAddressSpec = ideAddressSpecInit();
   public static final StructType scsiAddressSpec = scsiAddressSpecInit();
   public static final StructType sataAddressSpec = sataAddressSpecInit();
   public static final StructType connectionInfo = connectionInfoInit();
   public static final StructType connectionCreateSpec = connectionCreateSpecInit();
   public static final StructType connectionUpdateSpec = connectionUpdateSpecInit();

   private static StructType ideAddressInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("primary", new BooleanType());
      details = new StructType.FieldNameDetails("primary", "primary", "getPrimary", "setPrimary");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("master", new BooleanType());
      details = new StructType.FieldNameDetails("master", "master", "getMaster", "setMaster");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.ide_address_info", fields, IdeAddressInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType scsiAddressInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("bus", new IntegerType());
      details = new StructType.FieldNameDetails("bus", "bus", "getBus", "setBus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("unit", new IntegerType());
      details = new StructType.FieldNameDetails("unit", "unit", "getUnit", "setUnit");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.scsi_address_info", fields, ScsiAddressInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sataAddressInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("bus", new IntegerType());
      details = new StructType.FieldNameDetails("bus", "bus", "getBus", "setBus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("unit", new IntegerType());
      details = new StructType.FieldNameDetails("unit", "unit", "getUnit", "setUnit");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.sata_address_info", fields, SataAddressInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ideAddressSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("primary", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("primary", "primary", "getPrimary", "setPrimary");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("master", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("master", "master", "getMaster", "setMaster");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.ide_address_spec", fields, IdeAddressSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType scsiAddressSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("bus", new IntegerType());
      details = new StructType.FieldNameDetails("bus", "bus", "getBus", "setBus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("unit", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("unit", "unit", "getUnit", "setUnit");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.scsi_address_spec", fields, ScsiAddressSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sataAddressSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("bus", new IntegerType());
      details = new StructType.FieldNameDetails("bus", "bus", "getBus", "setBus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("unit", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("unit", "unit", "getUnit", "setUnit");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.sata_address_spec", fields, SataAddressSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType connectionInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("state", new EnumType("com.vmware.vcenter.vm.hardware.connection_state", ConnectionState.class));
      details = new StructType.FieldNameDetails("state", "state", "getState", "setState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("start_connected", new BooleanType());
      details = new StructType.FieldNameDetails("start_connected", "startConnected", "getStartConnected", "setStartConnected");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("allow_guest_control", new BooleanType());
      details = new StructType.FieldNameDetails("allow_guest_control", "allowGuestControl", "getAllowGuestControl", "setAllowGuestControl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.connection_info", fields, ConnectionInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType connectionCreateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("start_connected", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("start_connected", "startConnected", "getStartConnected", "setStartConnected");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("allow_guest_control", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("allow_guest_control", "allowGuestControl", "getAllowGuestControl", "setAllowGuestControl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.connection_create_spec", fields, ConnectionCreateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType connectionUpdateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("start_connected", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("start_connected", "startConnected", "getStartConnected", "setStartConnected");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("allow_guest_control", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("allow_guest_control", "allowGuestControl", "getAllowGuestControl", "setAllowGuestControl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.hardware.connection_update_spec", fields, ConnectionUpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }
}

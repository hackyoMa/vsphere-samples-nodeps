package com.vmware.vcenter.vm.guest;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vcenter.vm.GuestOS;
import com.vmware.vcenter.vm.GuestOSFamily;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class IdentityDefinitions {
   public static final StructType info = infoInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return IdentityDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new EnumType("com.vmware.vcenter.vm.guest_OS", GuestOS.class));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("family", new EnumType("com.vmware.vcenter.vm.guest_OS_family", GuestOSFamily.class));
      details = new StructType.FieldNameDetails("family", "family", "getFamily", "setFamily");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("full_name", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("full_name", "fullName", "getFullName", "setFullName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("host_name", new StringType());
      details = new StructType.FieldNameDetails("host_name", "hostName", "getHostName", "setHostName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ip_address", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ip_address", "ipAddress", "getIpAddress", "setIpAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.vm.guest.identity.info", fields, IdentityTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/vm/{vm}/guest/identity", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("vm", "vm");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef);
   }
}

package com.vmware.appliance.networking;

import com.vmware.appliance.networking.interfaces.Ipv4Definitions;
import com.vmware.appliance.networking.interfaces.Ipv6Definitions;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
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

public class InterfacesDefinitions {
   public static final StructType interfaceInfo = interfaceInfoInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return InterfacesDefinitions.interfaceInfo;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return InterfacesDefinitions.interfaceInfo;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType interfaceInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("status", new EnumType("com.vmware.appliance.networking.interfaces.interface_status", InterfacesTypes.InterfaceStatus.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("mac", new StringType());
      details = new StructType.FieldNameDetails("mac", "mac", "getMac", "setMac");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ipv4", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return Ipv4Definitions.info;
         }
      }));
      details = new StructType.FieldNameDetails("ipv4", "ipv4", "getIpv4", "setIpv4");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ipv6", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return Ipv6Definitions.info;
         }
      }));
      details = new StructType.FieldNameDetails("ipv6", "ipv6", "getIpv6", "setIpv6");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.interfaces.interface_info", fields, InterfacesTypes.InterfaceInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/appliance/networking/interfaces", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("interface_name", new IdType("com.vmware.appliance.networking.interfaces"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/networking/interfaces/{interface_name}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("interface_name", "interface_name");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__listDef, __getDef);
   }
}

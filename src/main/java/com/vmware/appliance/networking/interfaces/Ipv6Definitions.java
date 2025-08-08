package com.vmware.appliance.networking.interfaces;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Ipv6Definitions {
   public static final StructType address = addressInit();
   public static final StructType addressInfo = addressInfoInit();
   public static final StructType config = configInit();
   public static final StructType info = infoInit();
   public static final StructType __setInput = __setInputInit();
   public static final Type __setOutput = new VoidType();
   public static final OperationDef __setDef = __setDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return Ipv6Definitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType addressInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("address", new StringType());
      details = new StructType.FieldNameDetails("address", "address", "getAddress", "setAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("prefix", new IntegerType());
      details = new StructType.FieldNameDetails("prefix", "prefix", "getPrefix", "setPrefix");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.interfaces.ipv6.address", fields, Ipv6Types.Address.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType addressInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("origin", new EnumType("com.vmware.appliance.networking.interfaces.ipv6.origin", Ipv6Types.Origin.class));
      details = new StructType.FieldNameDetails("origin", "origin", "getOrigin", "setOrigin");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("status", new EnumType("com.vmware.appliance.networking.interfaces.ipv6.status", Ipv6Types.Status.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("address", new StringType());
      details = new StructType.FieldNameDetails("address", "address", "getAddress", "setAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("prefix", new IntegerType());
      details = new StructType.FieldNameDetails("prefix", "prefix", "getPrefix", "setPrefix");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.interfaces.ipv6.address_info", fields, Ipv6Types.AddressInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType configInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("dhcp", new BooleanType());
      details = new StructType.FieldNameDetails("dhcp", "dhcp", "getDhcp", "setDhcp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("autoconf", new BooleanType());
      details = new StructType.FieldNameDetails("autoconf", "autoconf", "getAutoconf", "setAutoconf");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("addresses", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return Ipv6Definitions.address;
         }
      }));
      details = new StructType.FieldNameDetails("addresses", "addresses", "getAddresses", "setAddresses");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_gateway", new StringType());
      details = new StructType.FieldNameDetails("default_gateway", "defaultGateway", "getDefaultGateway", "setDefaultGateway");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.interfaces.ipv6.config", fields, Ipv6Types.Config.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("dhcp", new BooleanType());
      details = new StructType.FieldNameDetails("dhcp", "dhcp", "getDhcp", "setDhcp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("autoconf", new BooleanType());
      details = new StructType.FieldNameDetails("autoconf", "autoconf", "getAutoconf", "setAutoconf");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("addresses", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return Ipv6Definitions.addressInfo;
         }
      }));
      details = new StructType.FieldNameDetails("addresses", "addresses", "getAddresses", "setAddresses");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_gateway", new StringType());
      details = new StructType.FieldNameDetails("default_gateway", "defaultGateway", "getDefaultGateway", "setDefaultGateway");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("configurable", new BooleanType());
      details = new StructType.FieldNameDetails("configurable", "configurable", "getConfigurable", "setConfigurable");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.interfaces.ipv6.info", fields, Ipv6Types.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __setInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("interface_name", new IdType("com.vmware.appliance.networking.interfaces"));
      fields.put("config", new TypeReference<StructType>() {
         public StructType resolve() {
            return Ipv6Definitions.config;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __setDefInit() {
      OperationDef operationDef = new OperationDef("set", "/appliance/networking/interfaces/{interface_name}/ipv6", "PUT", (String)null, (String)null);
      operationDef.registerPathVariable("interface_name", "interface_name");
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("interface_name", new IdType("com.vmware.appliance.networking.interfaces"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/networking/interfaces/{interface_name}/ipv6", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("interface_name", "interface_name");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__setDef, __getDef);
   }
}

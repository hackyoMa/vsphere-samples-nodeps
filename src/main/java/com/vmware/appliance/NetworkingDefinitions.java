package com.vmware.appliance;

import com.vmware.appliance.networking.InterfacesDefinitions;
import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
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
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class NetworkingDefinitions {
   public static final StructType DNSInfo = DNSInfoInit();
   public static final StructType info = infoInit();
   public static final StructType updateSpec = updateSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return NetworkingDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final OperationDef __updateDef = __updateDefInit();
   public static final StructType __resetInput = __resetInputInit();
   public static final Type __resetOutput = new VoidType();
   public static final OperationDef __resetDef = __resetDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType DNSInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("mode", new EnumType("com.vmware.appliance.networking.DNS_info.DNS_mode", NetworkingTypes.DNSInfo.DNSMode.class));
      details = new StructType.FieldNameDetails("mode", "mode", "getMode", "setMode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hostname", new StringType());
      details = new StructType.FieldNameDetails("hostname", "hostname", "getHostname", "setHostname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("servers", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("servers", "servers", "getServers", "setServers");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.DNS_info", fields, NetworkingTypes.DNSInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("dns", new TypeReference<StructType>() {
         public StructType resolve() {
            return NetworkingDefinitions.DNSInfo;
         }
      });
      details = new StructType.FieldNameDetails("dns", "dns", "getDns", "setDns");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("interfaces", new MapType(new IdType("com.vmware.appliance.networking.interfaces"), new TypeReference<StructType>() {
         public StructType resolve() {
            return InterfacesDefinitions.interfaceInfo;
         }
      }));
      details = new StructType.FieldNameDetails("interfaces", "interfaces", "getInterfaces", "setInterfaces");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.info", fields, NetworkingTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("ipv6_enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("ipv6_enabled", "ipv6Enabled", "getIpv6Enabled", "setIpv6Enabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.update_spec", fields, NetworkingTypes.UpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/networking", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return NetworkingDefinitions.updateSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/appliance/networking", "PATCH", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __resetInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __resetDefInit() {
      OperationDef operationDef = new OperationDef("reset", "/appliance/networking?action=reset", "POST", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __updateDef, __resetDef);
   }
}

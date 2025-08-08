package com.vmware.appliance.networking.dns;

import com.vmware.vapi.bindings.type.EnumType;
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

public class ServersDefinitions {
   public static final StructType DNSServerConfig = DNSServerConfigInit();
   public static final StructType message = messageInit();
   public static final StructType testStatusInfo = testStatusInfoInit();
   public static final StructType __testInput = __testInputInit();
   public static final Type __testOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return ServersDefinitions.testStatusInfo;
      }
   };
   public static final OperationDef __testDef = __testDefInit();
   public static final StructType __addInput = __addInputInit();
   public static final Type __addOutput = new VoidType();
   public static final OperationDef __addDef = __addDefInit();
   public static final StructType __setInput = __setInputInit();
   public static final Type __setOutput = new VoidType();
   public static final OperationDef __setDef = __setDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return ServersDefinitions.DNSServerConfig;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType DNSServerConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("mode", new EnumType("com.vmware.appliance.networking.dns.servers.DNS_server_mode", ServersTypes.DNSServerMode.class));
      details = new StructType.FieldNameDetails("mode", "mode", "getMode", "setMode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("servers", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("servers", "servers", "getServers", "setServers");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.dns.servers.DNS_server_config", fields, ServersTypes.DNSServerConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType messageInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("message", new StringType());
      details = new StructType.FieldNameDetails("message", "message", "getMessage", "setMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("result", new EnumType("com.vmware.appliance.networking.dns.servers.message_status", ServersTypes.MessageStatus.class));
      details = new StructType.FieldNameDetails("result", "result", "getResult", "setResult");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.dns.servers.message", fields, ServersTypes.Message.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType testStatusInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new EnumType("com.vmware.appliance.networking.dns.servers.test_status", ServersTypes.TestStatus.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return ServersDefinitions.message;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.dns.servers.test_status_info", fields, ServersTypes.TestStatusInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __testInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("servers", new ListType(new StringType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __testDefInit() {
      OperationDef operationDef = new OperationDef("test", "/appliance/networking/dns/servers/test", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __addInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("server", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __addDefInit() {
      OperationDef operationDef = new OperationDef("add", "/appliance/networking/dns/servers", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __setInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("config", new TypeReference<StructType>() {
         public StructType resolve() {
            return ServersDefinitions.DNSServerConfig;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __setDefInit() {
      OperationDef operationDef = new OperationDef("set", "/appliance/networking/dns/servers", "PUT", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/networking/dns/servers", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__testDef, __addDef, __setDef, __getDef);
   }
}

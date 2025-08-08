package com.vmware.appliance.networking;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SecretType;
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

public class ProxyDefinitions {
   public static final StructType config = configInit();
   public static final StructType testResult = testResultInit();
   public static final StructType __testInput = __testInputInit();
   public static final Type __testOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return ProxyDefinitions.testResult;
      }
   };
   public static final OperationDef __testDef = __testDefInit();
   public static final StructType __setInput = __setInputInit();
   public static final Type __setOutput = new VoidType();
   public static final OperationDef __setDef = __setDefInit();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new MapType(new EnumType("com.vmware.appliance.networking.proxy.protocol", ProxyTypes.Protocol.class), new TypeReference<StructType>() {
      public StructType resolve() {
         return ProxyDefinitions.config;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return ProxyDefinitions.config;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType configInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("server", new StringType());
      details = new StructType.FieldNameDetails("server", "server", "getServer", "setServer");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("port", new IntegerType());
      details = new StructType.FieldNameDetails("port", "port", "getPort", "setPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("username", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("username", "username", "getUsername", "setUsername");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("password", "password", "getPassword", "setPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new BooleanType());
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.proxy.config", fields, ProxyTypes.Config.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType testResultInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new EnumType("com.vmware.appliance.networking.proxy.server_status", ProxyTypes.ServerStatus.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("message", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("message", "message", "getMessage", "setMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.networking.proxy.test_result", fields, ProxyTypes.TestResult.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __testInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("host", new StringType());
      fields.put("protocol", new StringType());
      fields.put("config", new TypeReference<StructType>() {
         public StructType resolve() {
            return ProxyDefinitions.config;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __testDefInit() {
      OperationDef operationDef = new OperationDef("test", "/appliance/networking/proxy/{protocol}?action=test", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("protocol", "protocol");
      return operationDef;
   }

   private static StructType __setInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("protocol", new StringType());
      fields.put("config", new TypeReference<StructType>() {
         public StructType resolve() {
            return ProxyDefinitions.config;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __setDefInit() {
      OperationDef operationDef = new OperationDef("set", "/appliance/networking/proxy/{protocol}", "PUT", (String)null, (String)null);
      operationDef.registerPathVariable("protocol", "protocol");
      return operationDef;
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("protocol", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/appliance/networking/proxy/{protocol}", "DELETE", (String)null, (String)null);
      operationDef.registerPathVariable("protocol", "protocol");
      return operationDef;
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/appliance/networking/proxy", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("protocol", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/networking/proxy/{protocol}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("protocol", "protocol");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__testDef, __setDef, __deleteDef, __listDef, __getDef);
   }
}

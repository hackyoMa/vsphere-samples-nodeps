package com.vmware.appliance.logging;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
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

public class ForwardingDefinitions {
   public static final StructType config = configInit();
   public static final StructType connectionStatus = connectionStatusInit();
   public static final StructType __testInput = __testInputInit();
   public static final Type __testOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return ForwardingDefinitions.connectionStatus;
      }
   });
   public static final OperationDef __testDef = __testDefInit();
   public static final StructType __setInput = __setInputInit();
   public static final Type __setOutput = new VoidType();
   public static final OperationDef __setDef = __setDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return ForwardingDefinitions.config;
      }
   });
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType configInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("hostname", new StringType());
      details = new StructType.FieldNameDetails("hostname", "hostname", "getHostname", "setHostname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("port", new IntegerType());
      details = new StructType.FieldNameDetails("port", "port", "getPort", "setPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("protocol", new EnumType("com.vmware.appliance.logging.forwarding.protocol", ForwardingTypes.Protocol.class));
      details = new StructType.FieldNameDetails("protocol", "protocol", "getProtocol", "setProtocol");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.logging.forwarding.config", fields, ForwardingTypes.Config.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType connectionStatusInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("hostname", new StringType());
      details = new StructType.FieldNameDetails("hostname", "hostname", "getHostname", "setHostname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("state", new EnumType("com.vmware.appliance.logging.forwarding.connection_status.state", ForwardingTypes.ConnectionStatus.State.class));
      details = new StructType.FieldNameDetails("state", "state", "getState", "setState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("message", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("message", "message", "getMessage", "setMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("DOWN", Arrays.asList(new UnionValidator.FieldData("message", true)));
      caseFields.put("UP", Arrays.asList());
      caseFields.put("UNKNOWN", Arrays.asList());
      validators.add(new UnionValidator("state", caseFields));
      return new StructType("com.vmware.appliance.logging.forwarding.connection_status", fields, ForwardingTypes.ConnectionStatus.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __testInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("send_test_message", new OptionalType(new BooleanType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __testDefInit() {
      OperationDef operationDef = new OperationDef("test", "/appliance/logging/forwarding?action=test", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __setInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("cfg_list", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return ForwardingDefinitions.config;
         }
      }));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __setDefInit() {
      OperationDef operationDef = new OperationDef("set", "/appliance/logging/forwarding", "PUT", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/logging/forwarding", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__testDef, __setDef, __getDef);
   }
}

package com.vmware.appliance.networking.interfaces;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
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

public class Ipv4Definitions {
   public static final StructType config = configInit();
   public static final StructType info = infoInit();
   public static final StructType __setInput = __setInputInit();
   public static final Type __setOutput = new VoidType();
   public static final OperationDef __setDef = __setDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return Ipv4Definitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType configInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("mode", new EnumType("com.vmware.appliance.networking.interfaces.ipv4.mode", Ipv4Types.Mode.class));
      details = new StructType.FieldNameDetails("mode", "mode", "getMode", "setMode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("address", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("address", "address", "getAddress", "setAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("prefix", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("prefix", "prefix", "getPrefix", "setPrefix");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_gateway", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("default_gateway", "defaultGateway", "getDefaultGateway", "setDefaultGateway");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("STATIC", Arrays.asList(new UnionValidator.FieldData("address", false), new UnionValidator.FieldData("prefix", false)));
      caseFields.put("DHCP", Arrays.asList());
      caseFields.put("UNCONFIGURED", Arrays.asList());
      validators.add(new UnionValidator("mode", caseFields));
      return new StructType("com.vmware.appliance.networking.interfaces.ipv4.config", fields, Ipv4Types.Config.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("configurable", new BooleanType());
      details = new StructType.FieldNameDetails("configurable", "configurable", "getConfigurable", "setConfigurable");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("mode", new EnumType("com.vmware.appliance.networking.interfaces.ipv4.mode", Ipv4Types.Mode.class));
      details = new StructType.FieldNameDetails("mode", "mode", "getMode", "setMode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("address", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("address", "address", "getAddress", "setAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("prefix", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("prefix", "prefix", "getPrefix", "setPrefix");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_gateway", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("default_gateway", "defaultGateway", "getDefaultGateway", "setDefaultGateway");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("STATIC", Arrays.asList(new UnionValidator.FieldData("address", false), new UnionValidator.FieldData("prefix", false), new UnionValidator.FieldData("default_gateway", false)));
      caseFields.put("DHCP", Arrays.asList(new UnionValidator.FieldData("address", false), new UnionValidator.FieldData("prefix", false), new UnionValidator.FieldData("default_gateway", false)));
      caseFields.put("UNCONFIGURED", Arrays.asList());
      validators.add(new UnionValidator("mode", caseFields));
      return new StructType("com.vmware.appliance.networking.interfaces.ipv4.info", fields, Ipv4Types.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __setInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("interface_name", new IdType("com.vmware.appliance.networking.interfaces"));
      fields.put("config", new TypeReference<StructType>() {
         public StructType resolve() {
            return Ipv4Definitions.config;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __setDefInit() {
      OperationDef operationDef = new OperationDef("set", "/appliance/networking/interfaces/{interface_name}/ipv4", "PUT", (String)null, (String)null);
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
      OperationDef operationDef = new OperationDef("get", "/appliance/networking/interfaces/{interface_name}/ipv4", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("interface_name", "interface_name");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__setDef, __getDef);
   }
}

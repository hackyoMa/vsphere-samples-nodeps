package com.vmware.appliance.vmon;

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
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ServiceDefinitions {
   public static final StructType info = infoInit();
   public static final StructType updateSpec = updateSpecInit();
   public static final StructType __startInput = __startInputInit();
   public static final Type __startOutput = new VoidType();
   public static final OperationDef __startDef = __startDefInit();
   public static final StructType __stopInput = __stopInputInit();
   public static final Type __stopOutput = new VoidType();
   public static final OperationDef __stopDef = __stopDefInit();
   public static final StructType __restartInput = __restartInputInit();
   public static final Type __restartOutput = new VoidType();
   public static final OperationDef __restartDef = __restartDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return ServiceDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final OperationDef __updateDef = __updateDefInit();
   public static final StructType __listDetailsInput = __listDetailsInputInit();
   public static final Type __listDetailsOutput = new MapType(new IdType("com.vmware.appliance.vmon.Service"), new TypeReference<StructType>() {
      public StructType resolve() {
         return ServiceDefinitions.info;
      }
   });
   public static final OperationDef __listDetailsDef = __listDetailsDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name_key", new StringType());
      details = new StructType.FieldNameDetails("name_key", "nameKey", "getNameKey", "setNameKey");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description_key", new StringType());
      details = new StructType.FieldNameDetails("description_key", "descriptionKey", "getDescriptionKey", "setDescriptionKey");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("startup_type", new EnumType("com.vmware.appliance.vmon.service.startup_type", ServiceTypes.StartupType.class));
      details = new StructType.FieldNameDetails("startup_type", "startupType", "getStartupType", "setStartupType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("state", new EnumType("com.vmware.appliance.vmon.service.state", ServiceTypes.State.class));
      details = new StructType.FieldNameDetails("state", "state", "getState", "setState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("health", new OptionalType(new EnumType("com.vmware.appliance.vmon.service.health", ServiceTypes.Health.class)));
      details = new StructType.FieldNameDetails("health", "health", "getHealth", "setHealth");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("health_messages", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      })));
      details = new StructType.FieldNameDetails("health_messages", "healthMessages", "getHealthMessages", "setHealthMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("STARTED", Arrays.asList(new UnionValidator.FieldData("health", false), new UnionValidator.FieldData("health_messages", false)));
      caseFields.put("STARTING", Arrays.asList());
      caseFields.put("STOPPING", Arrays.asList());
      caseFields.put("STOPPED", Arrays.asList());
      validators.add(new UnionValidator("state", caseFields));
      return new StructType("com.vmware.appliance.vmon.service.info", fields, ServiceTypes.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("startup_type", new OptionalType(new EnumType("com.vmware.appliance.vmon.service.startup_type", ServiceTypes.StartupType.class)));
      details = new StructType.FieldNameDetails("startup_type", "startupType", "getStartupType", "setStartupType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.vmon.service.update_spec", fields, ServiceTypes.UpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __startInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("service", new IdType("com.vmware.appliance.vmon.Service"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __startDefInit() {
      OperationDef operationDef = new OperationDef("start", "/appliance/vmon/service/{id}/start", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("id", "service");
      return operationDef;
   }

   private static StructType __stopInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("service", new IdType("com.vmware.appliance.vmon.Service"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __stopDefInit() {
      OperationDef operationDef = new OperationDef("stop", "/appliance/vmon/service/{id}/stop", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("id", "service");
      return operationDef;
   }

   private static StructType __restartInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("service", new IdType("com.vmware.appliance.vmon.Service"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __restartDefInit() {
      OperationDef operationDef = new OperationDef("restart", "/appliance/vmon/service/{id}/restart", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("id", "service");
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("service", new IdType("com.vmware.appliance.vmon.Service"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/vmon/service/{id}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("id", "service");
      return operationDef;
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("service", new IdType("com.vmware.appliance.vmon.Service"));
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return ServiceDefinitions.updateSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __updateDefInit() {
      OperationDef operationDef = new OperationDef("update", "/appliance/vmon/service/{id}", "PATCH", (String)null, (String)null);
      operationDef.registerPathVariable("id", "service");
      return operationDef;
   }

   private static StructType __listDetailsInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDetailsDefInit() {
      OperationDef operationDef = new OperationDef("list_details", "/appliance/vmon/service", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__startDef, __stopDef, __restartDef, __getDef, __updateDef, __listDetailsDef);
   }
}

package com.vmware.vapi.metadata.cli;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CommandDefinitions {
   public static final StructType outputFieldInfo = outputFieldInfoInit();
   public static final StructType outputInfo = outputInfoInit();
   public static final StructType optionInfo = optionInfoInit();
   public static final StructType identity = identityInit();
   public static final StructType info = infoInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return CommandDefinitions.identity;
      }
   });
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return CommandDefinitions.info;
      }
   };
   public static final StructType __fingerprintInput = __fingerprintInputInit();
   public static final Type __fingerprintOutput = new StringType();

   private static StructType outputFieldInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("field_name", new StringType());
      details = new StructType.FieldNameDetails("field_name", "fieldName", "getFieldName", "setFieldName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("display_name", new StringType());
      details = new StructType.FieldNameDetails("display_name", "displayName", "getDisplayName", "setDisplayName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.cli.command.output_field_info", fields, CommandTypes.OutputFieldInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType outputInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("structure_id", new IdType("com.vmware.vapi.structure"));
      details = new StructType.FieldNameDetails("structure_id", "structureId", "getStructureId", "setStructureId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("output_fields", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return CommandDefinitions.outputFieldInfo;
         }
      }));
      details = new StructType.FieldNameDetails("output_fields", "outputFields", "getOutputFields", "setOutputFields");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.cli.command.output_info", fields, CommandTypes.OutputInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType optionInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("long_option", new StringType());
      details = new StructType.FieldNameDetails("long_option", "longOption", "getLongOption", "setLongOption");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("short_option", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("short_option", "shortOption", "getShortOption", "setShortOption");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("field_name", new StringType());
      details = new StructType.FieldNameDetails("field_name", "fieldName", "getFieldName", "setFieldName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new StringType());
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new StringType());
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("generic", new EnumType("com.vmware.vapi.metadata.cli.command.generic_type", CommandTypes.GenericType.class));
      details = new StructType.FieldNameDetails("generic", "generic", "getGeneric", "setGeneric");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.cli.command.option_info", fields, CommandTypes.OptionInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType identityInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("path", new StringType());
      details = new StructType.FieldNameDetails("path", "path", "getPath", "setPath");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.cli.command.identity", fields, CommandTypes.Identity.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("identity", new TypeReference<StructType>() {
         public StructType resolve() {
            return CommandDefinitions.identity;
         }
      });
      details = new StructType.FieldNameDetails("identity", "identity", "getIdentity", "setIdentity");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new StringType());
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("service_id", new IdType("com.vmware.vapi.service"));
      details = new StructType.FieldNameDetails("service_id", "serviceId", "getServiceId", "setServiceId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("operation_id", new IdType("com.vmware.vapi.operation"));
      details = new StructType.FieldNameDetails("operation_id", "operationId", "getOperationId", "setOperationId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("options", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return CommandDefinitions.optionInfo;
         }
      }));
      details = new StructType.FieldNameDetails("options", "options", "getOptions", "setOptions");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("formatter", new OptionalType(new EnumType("com.vmware.vapi.metadata.cli.command.formatter_type", CommandTypes.FormatterType.class)));
      details = new StructType.FieldNameDetails("formatter", "formatter", "getFormatter", "setFormatter");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("output_field_list", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return CommandDefinitions.outputInfo;
         }
      }));
      details = new StructType.FieldNameDetails("output_field_list", "outputFieldList", "getOutputFieldList", "setOutputFieldList");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.cli.command.info", fields, CommandTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("path", new OptionalType(new StringType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("identity", new TypeReference<StructType>() {
         public StructType resolve() {
            return CommandDefinitions.identity;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __fingerprintInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}

package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SetType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OperationDefinitions {
   public static final StructType dataDefinition = dataDefinitionInit();
   public static final StructType info = infoInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new SetType(new IdType("com.vmware.vapi.operation"));
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return OperationDefinitions.info;
      }
   };

   private static StructType dataDefinitionInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vapi.std.introspection.operation.data_definition.data_type", OperationTypes.DataDefinition.DataType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("element_definition", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return OperationDefinitions.dataDefinition;
         }
      }));
      details = new StructType.FieldNameDetails("element_definition", "elementDefinition", "getElementDefinition", "setElementDefinition");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("fields", new OptionalType(new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return OperationDefinitions.dataDefinition;
         }
      })));
      details = new StructType.FieldNameDetails("fields", "fields", "getFields", "setFields");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("OPTIONAL", Arrays.asList(new UnionValidator.FieldData("element_definition", false)));
      caseFields.put("LIST", Arrays.asList(new UnionValidator.FieldData("element_definition", false)));
      caseFields.put("STRUCTURE", Arrays.asList(new UnionValidator.FieldData("name", false), new UnionValidator.FieldData("fields", false)));
      caseFields.put("STRUCTURE_REF", Arrays.asList(new UnionValidator.FieldData("name", false)));
      caseFields.put("ERROR", Arrays.asList(new UnionValidator.FieldData("name", false), new UnionValidator.FieldData("fields", false)));
      caseFields.put("BINARY", Arrays.asList());
      caseFields.put("BOOLEAN", Arrays.asList());
      caseFields.put("DOUBLE", Arrays.asList());
      caseFields.put("DYNAMIC_STRUCTURE", Arrays.asList());
      caseFields.put("ANY_ERROR", Arrays.asList());
      caseFields.put("LONG", Arrays.asList());
      caseFields.put("OPAQUE", Arrays.asList());
      caseFields.put("SECRET", Arrays.asList());
      caseFields.put("STRING", Arrays.asList());
      caseFields.put("VOID", Arrays.asList());
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vapi.std.introspection.operation.data_definition", fields, OperationTypes.DataDefinition.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("input_definition", new TypeReference<StructType>() {
         public StructType resolve() {
            return OperationDefinitions.dataDefinition;
         }
      });
      details = new StructType.FieldNameDetails("input_definition", "inputDefinition", "getInputDefinition", "setInputDefinition");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("output_definition", new TypeReference<StructType>() {
         public StructType resolve() {
            return OperationDefinitions.dataDefinition;
         }
      });
      details = new StructType.FieldNameDetails("output_definition", "outputDefinition", "getOutputDefinition", "setOutputDefinition");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error_definitions", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return OperationDefinitions.dataDefinition;
         }
      }));
      details = new StructType.FieldNameDetails("error_definitions", "errorDefinitions", "getErrorDefinitions", "setErrorDefinitions");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.std.introspection.operation.info", fields, OperationTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("service_id", new IdType("com.vmware.vapi.service"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("service_id", new IdType("com.vmware.vapi.service"));
      fields.put("operation_id", new IdType("com.vmware.vapi.operation"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}

package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DoubleType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.internal.bindings.IsOneOfValidator;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType componentData = componentDataInit();
   public static final StructType componentInfo = componentInfoInit();
   public static final StructType constantInfo = constantInfoInit();
   public static final StructType constantValue = constantValueInit();
   public static final StructType elementMap = elementMapInit();
   public static final StructType elementValue = elementValueInit();
   public static final StructType enumerationInfo = enumerationInfoInit();
   public static final StructType enumerationValueInfo = enumerationValueInfoInit();
   public static final StructType errorInfo = errorInfoInit();
   public static final StructType fieldInfo = fieldInfoInit();
   public static final StructType genericInstantiation = genericInstantiationInit();
   public static final StructType operationInfo = operationInfoInit();
   public static final StructType operationResultInfo = operationResultInfoInit();
   public static final StructType packageInfo = packageInfoInit();
   public static final StructType primitiveValue = primitiveValueInit();
   public static final StructType serviceInfo = serviceInfoInit();
   public static final StructType structureInfo = structureInfoInit();
   public static final StructType type = typeInit();
   public static final StructType userDefinedType = userDefinedTypeInit();

   private static StructType componentDataInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("info", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.componentInfo;
         }
      });
      details = new StructType.FieldNameDetails("info", "info", "getInfo", "setInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("fingerprint", new StringType());
      details = new StructType.FieldNameDetails("fingerprint", "fingerprint", "getFingerprint", "setFingerprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.component_data", fields, ComponentData.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType componentInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("packages", new MapType(new IdType("com.vmware.vapi.package"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.packageInfo;
         }
      }));
      details = new StructType.FieldNameDetails("packages", "packages", "getPackages", "setPackages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metadata", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.elementMap;
         }
      }));
      details = new StructType.FieldNameDetails("metadata", "metadata", "getMetadata", "setMetadata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("documentation", new StringType());
      details = new StructType.FieldNameDetails("documentation", "documentation", "getDocumentation", "setDocumentation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.component_info", fields, ComponentInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType constantInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.type;
         }
      });
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("value", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.constantValue;
         }
      });
      details = new StructType.FieldNameDetails("value", "value", "getValue", "setValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("documentation", new StringType());
      details = new StructType.FieldNameDetails("documentation", "documentation", "getDocumentation", "setDocumentation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.constant_info", fields, ConstantInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType constantValueInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("category", new EnumType("com.vmware.vapi.metadata.metamodel.constant_value.category", ConstantValue.Category.class));
      details = new StructType.FieldNameDetails("category", "category", "getCategory", "setCategory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("primitive_value", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.primitiveValue;
         }
      }));
      details = new StructType.FieldNameDetails("primitive_value", "primitiveValue", "getPrimitiveValue", "setPrimitiveValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("list_value", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.primitiveValue;
         }
      })));
      details = new StructType.FieldNameDetails("list_value", "listValue", "getListValue", "setListValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("PRIMITIVE", Arrays.asList(new UnionValidator.FieldData("primitive_value", false)));
      caseFields.put("LIST", Arrays.asList(new UnionValidator.FieldData("list_value", false)));
      validators.add(new UnionValidator("category", caseFields));
      return new StructType("com.vmware.vapi.metadata.metamodel.constant_value", fields, ConstantValue.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType elementMapInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("elements", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.elementValue;
         }
      }));
      details = new StructType.FieldNameDetails("elements", "elements", "getElements", "setElements");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.element_map", fields, ElementMap.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType elementValueInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vapi.metadata.metamodel.element_value.type", ElementValue.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("long_value", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("long_value", "longValue", "getLongValue", "setLongValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("string_value", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("string_value", "stringValue", "getStringValue", "setStringValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("list_value", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("list_value", "listValue", "getListValue", "setListValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("structure_id", new OptionalType(new IdType("com.vmware.vapi.structure")));
      details = new StructType.FieldNameDetails("structure_id", "structureId", "getStructureId", "setStructureId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("structure_ids", new OptionalType(new ListType(new IdType("com.vmware.vapi.structure"))));
      details = new StructType.FieldNameDetails("structure_ids", "structureIds", "getStructureIds", "setStructureIds");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("LONG", Arrays.asList(new UnionValidator.FieldData("long_value", false)));
      caseFields.put("STRING", Arrays.asList(new UnionValidator.FieldData("string_value", false)));
      caseFields.put("STRING_LIST", Arrays.asList(new UnionValidator.FieldData("list_value", false)));
      caseFields.put("STRUCTURE_REFERENCE", Arrays.asList(new UnionValidator.FieldData("structure_id", false)));
      caseFields.put("STRUCTURE_REFERENCE_LIST", Arrays.asList(new UnionValidator.FieldData("structure_ids", false)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vapi.metadata.metamodel.element_value", fields, ElementValue.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType enumerationInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("values", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.enumerationValueInfo;
         }
      }));
      details = new StructType.FieldNameDetails("values", "values", "getValues", "setValues");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metadata", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.elementMap;
         }
      }));
      details = new StructType.FieldNameDetails("metadata", "metadata", "getMetadata", "setMetadata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("documentation", new StringType());
      details = new StructType.FieldNameDetails("documentation", "documentation", "getDocumentation", "setDocumentation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.enumeration_info", fields, EnumerationInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType enumerationValueInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("value", new StringType());
      details = new StructType.FieldNameDetails("value", "value", "getValue", "setValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metadata", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.elementMap;
         }
      }));
      details = new StructType.FieldNameDetails("metadata", "metadata", "getMetadata", "setMetadata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("documentation", new StringType());
      details = new StructType.FieldNameDetails("documentation", "documentation", "getDocumentation", "setDocumentation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.enumeration_value_info", fields, EnumerationValueInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType errorInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("structure_id", new IdType("com.vmware.vapi.structure"));
      details = new StructType.FieldNameDetails("structure_id", "structureId", "getStructureId", "setStructureId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("documentation", new StringType());
      details = new StructType.FieldNameDetails("documentation", "documentation", "getDocumentation", "setDocumentation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.error_info", fields, ErrorInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType fieldInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.type;
         }
      });
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metadata", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.elementMap;
         }
      }));
      details = new StructType.FieldNameDetails("metadata", "metadata", "getMetadata", "setMetadata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("documentation", new StringType());
      details = new StructType.FieldNameDetails("documentation", "documentation", "getDocumentation", "setDocumentation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.field_info", fields, FieldInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType genericInstantiationInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("generic_type", new EnumType("com.vmware.vapi.metadata.metamodel.generic_instantiation.generic_type", GenericInstantiation.GenericType.class));
      details = new StructType.FieldNameDetails("generic_type", "genericType", "getGenericType", "setGenericType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("element_type", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.type;
         }
      }));
      details = new StructType.FieldNameDetails("element_type", "elementType", "getElementType", "setElementType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("map_key_type", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.type;
         }
      }));
      details = new StructType.FieldNameDetails("map_key_type", "mapKeyType", "getMapKeyType", "setMapKeyType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("map_value_type", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.type;
         }
      }));
      details = new StructType.FieldNameDetails("map_value_type", "mapValueType", "getMapValueType", "setMapValueType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("LIST", Arrays.asList(new UnionValidator.FieldData("element_type", false)));
      caseFields.put("OPTIONAL", Arrays.asList(new UnionValidator.FieldData("element_type", false)));
      caseFields.put("SET", Arrays.asList(new UnionValidator.FieldData("element_type", false)));
      caseFields.put("MAP", Arrays.asList(new UnionValidator.FieldData("map_key_type", false), new UnionValidator.FieldData("map_value_type", false)));
      validators.add(new UnionValidator("generic_type", caseFields));
      return new StructType("com.vmware.vapi.metadata.metamodel.generic_instantiation", fields, GenericInstantiation.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType operationInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("params", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.fieldInfo;
         }
      }));
      details = new StructType.FieldNameDetails("params", "params", "getParams", "setParams");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("output", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.operationResultInfo;
         }
      });
      details = new StructType.FieldNameDetails("output", "output", "getOutput", "setOutput");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("errors", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.errorInfo;
         }
      }));
      details = new StructType.FieldNameDetails("errors", "errors", "getErrors", "setErrors");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metadata", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.elementMap;
         }
      }));
      details = new StructType.FieldNameDetails("metadata", "metadata", "getMetadata", "setMetadata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("documentation", new StringType());
      details = new StructType.FieldNameDetails("documentation", "documentation", "getDocumentation", "setDocumentation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.operation_info", fields, OperationInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType operationResultInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.type;
         }
      });
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metadata", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.elementMap;
         }
      }));
      details = new StructType.FieldNameDetails("metadata", "metadata", "getMetadata", "setMetadata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("documentation", new StringType());
      details = new StructType.FieldNameDetails("documentation", "documentation", "getDocumentation", "setDocumentation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.operation_result_info", fields, OperationResultInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType packageInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("structures", new MapType(new IdType("com.vmware.vapi.structure"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.structureInfo;
         }
      }));
      details = new StructType.FieldNameDetails("structures", "structures", "getStructures", "setStructures");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enumerations", new MapType(new IdType("com.vmware.vapi.enumeration"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.enumerationInfo;
         }
      }));
      details = new StructType.FieldNameDetails("enumerations", "enumerations", "getEnumerations", "setEnumerations");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("services", new MapType(new IdType("com.vmware.vapi.service"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.serviceInfo;
         }
      }));
      details = new StructType.FieldNameDetails("services", "services", "getServices", "setServices");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metadata", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.elementMap;
         }
      }));
      details = new StructType.FieldNameDetails("metadata", "metadata", "getMetadata", "setMetadata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("documentation", new StringType());
      details = new StructType.FieldNameDetails("documentation", "documentation", "getDocumentation", "setDocumentation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.package_info", fields, PackageInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType primitiveValueInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vapi.metadata.metamodel.primitive_value.type", PrimitiveValue.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("boolean_value", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("boolean_value", "booleanValue", "getBooleanValue", "setBooleanValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("double_value", new OptionalType(new DoubleType()));
      details = new StructType.FieldNameDetails("double_value", "doubleValue", "getDoubleValue", "setDoubleValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("long_value", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("long_value", "longValue", "getLongValue", "setLongValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("string_value", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("string_value", "stringValue", "getStringValue", "setStringValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("BOOLEAN", Arrays.asList(new UnionValidator.FieldData("boolean_value", false)));
      caseFields.put("DOUBLE", Arrays.asList(new UnionValidator.FieldData("double_value", false)));
      caseFields.put("LONG", Arrays.asList(new UnionValidator.FieldData("long_value", false)));
      caseFields.put("STRING", Arrays.asList(new UnionValidator.FieldData("string_value", false)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vapi.metadata.metamodel.primitive_value", fields, PrimitiveValue.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType serviceInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("operations", new MapType(new IdType("com.vmware.vapi.operation"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.operationInfo;
         }
      }));
      details = new StructType.FieldNameDetails("operations", "operations", "getOperations", "setOperations");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("structures", new MapType(new IdType("com.vmware.vapi.structure"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.structureInfo;
         }
      }));
      details = new StructType.FieldNameDetails("structures", "structures", "getStructures", "setStructures");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enumerations", new MapType(new IdType("com.vmware.vapi.enumeration"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.enumerationInfo;
         }
      }));
      details = new StructType.FieldNameDetails("enumerations", "enumerations", "getEnumerations", "setEnumerations");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("constants", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.constantInfo;
         }
      }));
      details = new StructType.FieldNameDetails("constants", "constants", "getConstants", "setConstants");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metadata", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.elementMap;
         }
      }));
      details = new StructType.FieldNameDetails("metadata", "metadata", "getMetadata", "setMetadata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("documentation", new StringType());
      details = new StructType.FieldNameDetails("documentation", "documentation", "getDocumentation", "setDocumentation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.service_info", fields, ServiceInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType structureInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new EnumType("com.vmware.vapi.metadata.metamodel.structure_info.type", StructureInfo.Type.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enumerations", new MapType(new IdType("com.vmware.vapi.enumeration"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.enumerationInfo;
         }
      }));
      details = new StructType.FieldNameDetails("enumerations", "enumerations", "getEnumerations", "setEnumerations");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("constants", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.constantInfo;
         }
      }));
      details = new StructType.FieldNameDetails("constants", "constants", "getConstants", "setConstants");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("fields", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.fieldInfo;
         }
      }));
      details = new StructType.FieldNameDetails("fields", "fields", "getFields", "setFields");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metadata", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.elementMap;
         }
      }));
      details = new StructType.FieldNameDetails("metadata", "metadata", "getMetadata", "setMetadata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("documentation", new StringType());
      details = new StructType.FieldNameDetails("documentation", "documentation", "getDocumentation", "setDocumentation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.metamodel.structure_info", fields, StructureInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType typeInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("category", new EnumType("com.vmware.vapi.metadata.metamodel.type.category", Type.Category.class));
      details = new StructType.FieldNameDetails("category", "category", "getCategory", "setCategory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("builtin_type", new OptionalType(new EnumType("com.vmware.vapi.metadata.metamodel.type.builtin_type", Type.BuiltinType.class)));
      details = new StructType.FieldNameDetails("builtin_type", "builtinType", "getBuiltinType", "setBuiltinType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_defined_type", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.userDefinedType;
         }
      }));
      details = new StructType.FieldNameDetails("user_defined_type", "userDefinedType", "getUserDefinedType", "setUserDefinedType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("generic_instantiation", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.genericInstantiation;
         }
      }));
      details = new StructType.FieldNameDetails("generic_instantiation", "genericInstantiation", "getGenericInstantiation", "setGenericInstantiation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("BUILTIN", Arrays.asList(new UnionValidator.FieldData("builtin_type", false)));
      caseFields.put("USER_DEFINED", Arrays.asList(new UnionValidator.FieldData("user_defined_type", false)));
      caseFields.put("GENERIC", Arrays.asList(new UnionValidator.FieldData("generic_instantiation", false)));
      validators.add(new UnionValidator("category", caseFields));
      return new StructType("com.vmware.vapi.metadata.metamodel.type", fields, Type.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType userDefinedTypeInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("resource_type", new StringType());
      details = new StructType.FieldNameDetails("resource_type", "resourceType", "getResourceType", "setResourceType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("resource_id", new IdType(new String[]{"com.vmware.vapi.structure", "com.vmware.vapi.enumeration"}, "resource_type"));
      details = new StructType.FieldNameDetails("resource_id", "resourceId", "getResourceId", "setResourceId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      validators.add(new IsOneOfValidator("resource_type", new String[]{"com.vmware.vapi.structure", "com.vmware.vapi.enumeration"}));
      return new StructType("com.vmware.vapi.metadata.metamodel.user_defined_type", fields, UserDefinedType.class, validators, false, (List)null, fieldNameDetails);
   }
}

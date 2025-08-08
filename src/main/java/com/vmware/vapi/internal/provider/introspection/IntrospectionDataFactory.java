package com.vmware.vapi.internal.provider.introspection;

import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.core.InterfaceDefinition;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.core.ProviderDefinition;
import com.vmware.vapi.data.AnyErrorDefinition;
import com.vmware.vapi.data.BlobDefinition;
import com.vmware.vapi.data.BooleanDefinition;
import com.vmware.vapi.data.DataDefinition;
import com.vmware.vapi.data.DataType;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.DefinitionVisitor;
import com.vmware.vapi.data.DoubleDefinition;
import com.vmware.vapi.data.DynamicStructDefinition;
import com.vmware.vapi.data.ErrorDefinition;
import com.vmware.vapi.data.IntegerDefinition;
import com.vmware.vapi.data.ListDefinition;
import com.vmware.vapi.data.ListValue;
import com.vmware.vapi.data.OpaqueDefinition;
import com.vmware.vapi.data.OptionalDefinition;
import com.vmware.vapi.data.OptionalValue;
import com.vmware.vapi.data.SecretDefinition;
import com.vmware.vapi.data.StringDefinition;
import com.vmware.vapi.data.StringValue;
import com.vmware.vapi.data.StructDefinition;
import com.vmware.vapi.data.StructRefDefinition;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.data.VoidDefinition;
import com.vmware.vapi.internal.data.ReferenceResolver;
import com.vmware.vapi.provider.introspection.IntrospectionConstants;
import com.vmware.vapi.std.StandardDataFactory;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class IntrospectionDataFactory {
   public static final MethodIdentifier PROVIDER_GET_METHOD_ID;
   public static final MethodIdentifier SERVICE_LIST_METHOD_ID;
   public static final MethodIdentifier SERVICE_GET_METHOD_ID;
   public static final MethodIdentifier OPERATION_GET_METHOD_ID;
   public static final MethodIdentifier OPERATION_LIST_METHOD_ID;
   public static final String SERVICE_GET_METHOD_ID_PARAM = "id";
   public static final String OPERATION_GET_METHOD_SERVICE_ID_PARAM = "service_id";
   public static final String OPERATION_GET_METHOD_OPERATION_ID_PARAM = "operation_id";
   public static final String OPERATION_LIST_METHOD_SERVICE_ID_PARAM = "service_id";
   public static final String PROVIDER_INFO_NAME = "com.vmware.vapi.std.introspection.provider.info";
   public static final String SERVICE_INFO_NAME = "com.vmware.vapi.std.introspection.service.info";
   public static final String OPERATION_INFO_NAME = "com.vmware.vapi.std.introspection.operation.info";
   public static final String OPERATION_DATA_DEF_NAME = "com.vmware.vapi.std.introspection.operation.data_definition";
   public static final String DATA_DEFINITION_NAME = "com.vmware.vapi.std.introspection.operation.data_definition";
   public static final String DATA_DEF_FIELDS_MAP_ENTRY_NAME = "map-entry";
   public static final String PROVIDER_INFO_FIELD_ID = "id";
   public static final String PROVIDER_INFO_FIELD_CHECKSUM = "checksum";
   public static final String SERVICE_INFO_FIELD_OPERATIONS = "operations";
   public static final String OPERATION_INFO_FIELD_INPUTDEF = "input_definition";
   public static final String OPERATION_INFO_FIELD_OUTPUTDEF = "output_definition";
   public static final String OPERATION_INFO_FIELD_ERRORDEF = "error_definitions";
   public static final String DATA_DEFINITION_FIELD_TYPE = "type";
   public static final String DATA_DEFINITION_FIELD_ELEMENT_DEF = "element_definition";
   public static final String DATA_DEFINITION_FIELD_NAME = "name";
   public static final String DATA_DEFINITION_FIELD_FIELDS = "fields";
   public static final String MAP_KEY_FIELD = "key";
   public static final String MAP_VALUE_FIELD = "value";
   public static final StructDefinition PROVIDER_INFO_DEF;
   public static final StructDefinition SERVICE_INFO_DEF;
   public static final StructDefinition OPERATION_INFO_DEF;
   public static final StructDefinition OPERATION_DATA_DEF_DEF;
   public static final StructDefinition DATA_DEFINITION_FIELDS_MAP_DEF;
   public static final ErrorDefinition NOT_FOUND_ERROR_INFO_DEF;
   public static final String DATA_TYPE_VOID = "VOID";
   public static final String DATA_TYPE_LONG = "LONG";
   public static final String DATA_TYPE_DOUBLE = "DOUBLE";
   public static final String DATA_TYPE_BOOLEAN = "BOOLEAN";
   public static final String DATA_TYPE_BINARY = "BINARY";
   public static final String DATA_TYPE_STRING = "STRING";
   public static final String DATA_TYPE_ERROR = "ERROR";
   public static final String DATA_TYPE_OPTIONAL = "OPTIONAL";
   public static final String DATA_TYPE_LIST = "LIST";
   public static final String DATA_TYPE_STRUCTURE = "STRUCTURE";
   public static final String DATA_TYPE_OPAQUE = "OPAQUE";
   public static final String DATA_TYPE_SECRET = "SECRET";
   public static final String DATA_TYPE_STRUCTURE_REF = "STRUCTURE_REF";
   public static final String DATA_TYPE_DYNAMIC_STRUCTURE = "DYNAMIC_STRUCTURE";
   public static final String DATA_TYPE_ANY_ERROR = "ANY_ERROR";

   public static DataValue toProviderInfo(ProviderDefinition provider) {
      StructValue result = PROVIDER_INFO_DEF.newInstance();
      result.setField("id", provider.getIdentifier());
      result.setField("checksum", provider.getCheckSum());
      return result;
   }

   public static ListValue toServiceIdList(Set<InterfaceIdentifier> ifaceIds) {
      ListValue list = new ListValue();
      Iterator i$ = ifaceIds.iterator();

      while(i$.hasNext()) {
         InterfaceIdentifier iId = (InterfaceIdentifier)i$.next();
         list.add(new StringValue(iId.getName()));
      }

      return list;
   }

   public static DataValue toServiceInfo(InterfaceDefinition iface) {
      StructValue result = SERVICE_INFO_DEF.newInstance();
      ListValue operations = toMethodIdList(iface);
      result.setField("operations", (DataValue)operations);
      return result;
   }

   public static ListValue toMethodIdList(InterfaceDefinition iface) {
      ListValue operations = new ListValue();
      Iterator i$ = iface.getMethodIdentifiers().iterator();

      while(i$.hasNext()) {
         MethodIdentifier methodId = (MethodIdentifier)i$.next();
         operations.add(new StringValue(methodId.getName()));
      }

      return operations;
   }

   public static StructValue toOperationInfo(MethodDefinition method) {
      StructValue result = OPERATION_INFO_DEF.newInstance();
      result.setField("input_definition", toDataDefinition(method.getInputDefinition()));
      result.setField("output_definition", toDataDefinition(method.getOutputDefinition()));
      result.setField("error_definitions", (DataValue)toDataDefinitionList(method.getErrorDefinitions()));
      return result;
   }

   public static DataValue toDataDefinition(DataDefinition dataDef) {
      IntrospectionDataFactory.DefinitionVisitorImpl visitor = new IntrospectionDataFactory.DefinitionVisitorImpl();
      dataDef.accept(visitor);
      return visitor.getValue();
   }

   public static ListValue toDataDefinitionList(Set<? extends DataDefinition> dataDefs) {
      ListValue result = new ListValue();
      Iterator i$ = dataDefs.iterator();

      while(i$.hasNext()) {
         DataDefinition def = (DataDefinition)i$.next();
         result.add(toDataDefinition(def));
      }

      return result;
   }

   private static String typeToString(DataType type) {
      switch(type) {
      case VOID:
         return "VOID";
      case INTEGER:
         return "LONG";
      case DOUBLE:
         return "DOUBLE";
      case BOOLEAN:
         return "BOOLEAN";
      case BLOB:
         return "BINARY";
      case STRING:
         return "STRING";
      case ERROR:
         return "ERROR";
      case OPTIONAL:
         return "OPTIONAL";
      case LIST:
         return "LIST";
      case STRUCTURE:
         return "STRUCTURE";
      case OPAQUE:
         return "OPAQUE";
      case SECRET:
         return "SECRET";
      case STRUCTURE_REF:
         return "STRUCTURE_REF";
      case DYNAMIC_STRUCTURE:
         return "DYNAMIC_STRUCTURE";
      case ANY_ERROR:
         return "ANY_ERROR";
      default:
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.unknown.data.type.enum", type.toString()));
      }
   }

   public static StructValue createMethodInput() {
      return new StructValue("operation-input");
   }

   public static ProviderDefinition fromProviderInfo(DataValue value) {
      try {
         StructValue struct = toStruct(value, "com.vmware.vapi.std.introspection.provider.info");
         String id = struct.getString("id");
         String checkSum = struct.getString("checksum");
         return new ProviderDefinition(id, checkSum);
      } catch (RuntimeException var4) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.provider.info.error"), var4);
      }
   }

   static DataDefinition fromDataDefinition(DataValue value, ReferenceResolver referenceResolver) {
      try {
         return fromDataDefinitionImpl(value, referenceResolver);
      } catch (RuntimeException var3) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.def.error"), var3);
      }
   }

   private static DataDefinition fromDataDefinitionImpl(DataValue value, ReferenceResolver referenceResolver) {
      StructValue struct = toStruct(value, "com.vmware.vapi.std.introspection.operation.data_definition");
      String typeName = struct.getString("type");
      if ("VOID".equals(typeName)) {
         return VoidDefinition.getInstance();
      } else if ("LONG".equals(typeName)) {
         return IntegerDefinition.getInstance();
      } else if ("DOUBLE".equals(typeName)) {
         return DoubleDefinition.getInstance();
      } else if ("BOOLEAN".equals(typeName)) {
         return BooleanDefinition.getInstance();
      } else if ("BINARY".equals(typeName)) {
         return BlobDefinition.getInstance();
      } else if ("STRING".equals(typeName)) {
         return StringDefinition.getInstance();
      } else if ("OPAQUE".equals(typeName)) {
         return OpaqueDefinition.getInstance();
      } else if ("SECRET".equals(typeName)) {
         return SecretDefinition.getInstance();
      } else if ("DYNAMIC_STRUCTURE".equals(typeName)) {
         return DynamicStructDefinition.getInstance();
      } else if ("ANY_ERROR".equals(typeName)) {
         return AnyErrorDefinition.getInstance();
      } else if ("OPTIONAL".equals(typeName)) {
         return new OptionalDefinition(getElementDefinition(struct, referenceResolver));
      } else if ("LIST".equals(typeName)) {
         return new ListDefinition(getElementDefinition(struct, referenceResolver));
      } else {
         boolean isError = "ERROR".equals(typeName);
         if (!isError && !"STRUCTURE".equals(typeName)) {
            if ("STRUCTURE_REF".equals(typeName)) {
               StructRefDefinition r = new StructRefDefinition(getDataDefinitionName(struct));
               referenceResolver.addReference(r);
               return r;
            } else {
               throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.unknown.data.type.value", typeName));
            }
         } else {
            String name = getDataDefinitionName(struct);
            Map<String, DataDefinition> fields = getDataDefinitionFields(struct, typeName, referenceResolver);
            if (isError) {
               return new ErrorDefinition(name, fields);
            } else {
               StructDefinition d = new StructDefinition(name, fields);
               referenceResolver.addDefinition(d);
               return d;
            }
         }
      }
   }

   private static String getDataDefinitionName(StructValue struct) {
      try {
         return struct.getOptional("name").getString();
      } catch (RuntimeException var2) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.def.name.error"), var2);
      }
   }

   private static Map<String, DataDefinition> getDataDefinitionFields(StructValue struct, String typeName, ReferenceResolver referenceResolver) {
      ListValue list;
      try {
         list = struct.getOptional("fields").getList();
      } catch (RuntimeException var7) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.def.fields.error"), var7);
      }

      Map<String, DataDefinition> fields = new HashMap();
      Iterator i$ = list.iterator();

      while(i$.hasNext()) {
         DataValue e = (DataValue)i$.next();
         addDataDefinitionFieldsEntry(fields, e, referenceResolver);
      }

      return fields;
   }

   private static void addDataDefinitionFieldsEntry(Map<String, DataDefinition> fields, DataValue value, ReferenceResolver referenceResolver) {
      try {
         StructValue mapEntryStruct = toStruct(value, "map-entry");
         String key = mapEntryStruct.getString("key");
         StructValue fieldDefStruct = mapEntryStruct.getStruct("value");
         DataDefinition fieldDef = fromDataDefinition(fieldDefStruct, referenceResolver);
         fields.put(key, fieldDef);
      } catch (RuntimeException var7) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.def.fields.entry.error"), var7);
      }
   }

   private static DataDefinition getElementDefinition(StructValue dataDef, ReferenceResolver referenceResolver) {
      try {
         return fromDataDefinition(dataDef.getOptional("element_definition").getStruct(), referenceResolver);
      } catch (RuntimeException var3) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.def.element.error"), var3);
      }
   }

   public static MethodDefinition fromOperationInfo(DataValue value, MethodIdentifier methodId) {
      try {
         return fromOperationInfoImpl(value, methodId);
      } catch (RuntimeException var3) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.operation.info.error"), var3);
      }
   }

   private static MethodDefinition fromOperationInfoImpl(DataValue value, MethodIdentifier methodId) {
      StructValue struct = toStruct(value, "com.vmware.vapi.std.introspection.operation.info");
      DataDefinition inputDef = getOperationInfoDefinitionField(struct, "input_definition");
      DataDefinition outputDef = getOperationInfoDefinitionField(struct, "output_definition");
      ListValue list = getErrorsFromOperationInfo(struct);
      Set<ErrorDefinition> errors = new HashSet();
      Iterator i$ = list.iterator();

      while(i$.hasNext()) {
         DataValue e = (DataValue)i$.next();
         errors.add(fromErrorDefinition(e));
      }

      return new MethodDefinition(methodId, inputDef, outputDef, errors);
   }

   private static DataDefinition getOperationInfoDefinitionField(StructValue opInfo, String fieldName) {
      try {
         ReferenceResolver resolver = new ReferenceResolver();
         DataDefinition def = fromDataDefinition(opInfo.getField(fieldName), resolver);
         resolver.resolveReferences();
         return def;
      } catch (RuntimeException var4) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.operation.info.def.error", fieldName), var4);
      }
   }

   private static ErrorDefinition fromErrorDefinition(DataValue value) {
      try {
         StructValue struct = toStruct(value, "com.vmware.vapi.std.introspection.operation.data_definition");
         String typeName = struct.getString("type");
         if (!"ERROR".equals(typeName)) {
            throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.operation.info.error.def.invalid.type", typeName));
         } else {
            ReferenceResolver resolver = new ReferenceResolver();
            String name = getDataDefinitionName(struct);
            Map<String, DataDefinition> fields = getDataDefinitionFields(struct, typeName, resolver);
            ErrorDefinition errorDef = new ErrorDefinition(name, fields);
            resolver.resolveReferences();
            return errorDef;
         }
      } catch (RuntimeException var7) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.operation.info.error.def.error"), var7);
      }
   }

   private static ListValue getErrorsFromOperationInfo(StructValue operationInfo) {
      return operationInfo.getList("error_definitions");
   }

   private static MethodIdentifier fromOperationId(DataValue value, InterfaceIdentifier ifaceId) {
      if (!(value instanceof StringValue)) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.operation.id.error", getValueName(value)));
      } else {
         StringValue methodName = (StringValue)value;
         return new MethodIdentifier(ifaceId, methodName.getValue());
      }
   }

   public static InterfaceDefinition fromServiceInfo(DataValue value, InterfaceIdentifier ifaceId) {
      try {
         Set<MethodIdentifier> methods = new HashSet();
         StructValue struct = toStruct(value, "com.vmware.vapi.std.introspection.service.info");
         ListValue list = struct.getList("operations");
         Iterator i$ = list.iterator();

         while(i$.hasNext()) {
            DataValue e = (DataValue)i$.next();
            methods.add(fromOperationId(e, ifaceId));
         }

         return new InterfaceDefinition(ifaceId, methods);
      } catch (RuntimeException var7) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.service.info.error"), var7);
      }
   }

   private static InterfaceIdentifier fromServiceId(DataValue value) {
      if (!(value instanceof StringValue)) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.service.id.error", getValueName(value)));
      } else {
         StringValue s = (StringValue)value;
         return new InterfaceIdentifier(s.getValue());
      }
   }

   public static Set<InterfaceIdentifier> fromServiceIdList(DataValue value) {
      if (!(value instanceof ListValue)) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.service.id.list.error", getValueName(value)));
      } else {
         ListValue list = (ListValue)value;
         Set<InterfaceIdentifier> services = new HashSet();
         Iterator i$ = list.iterator();

         while(i$.hasNext()) {
            DataValue e = (DataValue)i$.next();
            services.add(fromServiceId(e));
         }

         return services;
      }
   }

   public static void addErrorsToOperationInfo(DataValue operationInfo, Iterable<? extends DataValue> extraErrors) {
      try {
         addErrorsToOperationInfoImpl(operationInfo, extraErrors);
      } catch (RuntimeException var3) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.operation.info.error.def.add.error"), var3);
      }
   }

   private static void addErrorsToOperationInfoImpl(DataValue operationInfo, Iterable<? extends DataValue> extraErrors) {
      StructValue struct = toStruct(operationInfo, "com.vmware.vapi.std.introspection.operation.info");
      ListValue errorList = getErrorsFromOperationInfo(struct);
      Set<String> errorNames = getErrorNames(errorList);
      Iterator i$ = extraErrors.iterator();

      while(i$.hasNext()) {
         DataValue e = (DataValue)i$.next();
         StructValue errorStruct = toStruct(e, "com.vmware.vapi.std.introspection.operation.data_definition");
         String name = getDataDefinitionName(errorStruct);
         if (!errorNames.contains(name)) {
            errorList.add(e);
         }
      }

   }

   private static Set<String> getErrorNames(Iterable<DataValue> errors) {
      Set<String> errorNames = new HashSet();
      Iterator i$ = errors.iterator();

      while(i$.hasNext()) {
         DataValue e = (DataValue)i$.next();
         StructValue struct = toStruct(e, "com.vmware.vapi.std.introspection.operation.data_definition");
         errorNames.add(getDataDefinitionName(struct));
      }

      return errorNames;
   }

   private static StructValue toStruct(DataValue value, String expectedStructName) {
      if (!(value instanceof StructValue)) {
         throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.struct.type.error", expectedStructName, getValueName(value)));
      } else {
         StructValue struct = (StructValue)value;
         if (!expectedStructName.equals(struct.getName())) {
            throw new IntrospectionException(MessageFactory.getMessage("vapi.introspection.data.struct.name.error", expectedStructName, struct.getName()));
         } else {
            return struct;
         }
      }
   }

   private static String getValueName(DataValue value) {
      return value != null ? value.getType().name() : "null";
   }

   static {
      PROVIDER_GET_METHOD_ID = new MethodIdentifier(IntrospectionConstants.PROVIDER_INTROSPECTION_SERVICE_ID, "get");
      SERVICE_LIST_METHOD_ID = new MethodIdentifier(IntrospectionConstants.SERVICE_INTROSPECTION_SERVICE_ID, "list");
      SERVICE_GET_METHOD_ID = new MethodIdentifier(IntrospectionConstants.SERVICE_INTROSPECTION_SERVICE_ID, "get");
      OPERATION_GET_METHOD_ID = new MethodIdentifier(IntrospectionConstants.OPERATION_INTROSPECTION_SERVICE_ID, "get");
      OPERATION_LIST_METHOD_ID = new MethodIdentifier(IntrospectionConstants.OPERATION_INTROSPECTION_SERVICE_ID, "list");
      Map<String, DataDefinition> fields1 = new HashMap();
      fields1.put("id", StringDefinition.getInstance());
      fields1.put("checksum", StringDefinition.getInstance());
      PROVIDER_INFO_DEF = new StructDefinition("com.vmware.vapi.std.introspection.provider.info", fields1);
      Map<String, DataDefinition> fields = Collections.singletonMap("operations", new ListDefinition(StringDefinition.getInstance()));
      SERVICE_INFO_DEF = new StructDefinition("com.vmware.vapi.std.introspection.service.info", fields);
      StructRefDefinition OPERATION_DATA_DEF_REF_DEF = new StructRefDefinition("com.vmware.vapi.std.introspection.operation.data_definition");
      fields = new HashMap();
      fields.put("key", StringDefinition.getInstance());
      fields.put("value", OPERATION_DATA_DEF_REF_DEF);
      DATA_DEFINITION_FIELDS_MAP_DEF = new StructDefinition("map-entry", fields);
      fields = new HashMap();
      fields.put("type", StringDefinition.getInstance());
      fields.put("element_definition", new OptionalDefinition(OPERATION_DATA_DEF_REF_DEF));
      fields.put("name", new OptionalDefinition(StringDefinition.getInstance()));
      fields.put("fields", new OptionalDefinition(new ListDefinition(DATA_DEFINITION_FIELDS_MAP_DEF)));
      OPERATION_DATA_DEF_DEF = new StructDefinition("com.vmware.vapi.std.introspection.operation.data_definition", fields);
      OPERATION_DATA_DEF_REF_DEF.setTarget(OPERATION_DATA_DEF_DEF);
      fields = new HashMap();
      fields.put("input_definition", OPERATION_DATA_DEF_DEF);
      fields.put("output_definition", OPERATION_DATA_DEF_DEF);
      fields.put("error_definitions", new ListDefinition(OPERATION_DATA_DEF_DEF));
      OPERATION_INFO_DEF = new StructDefinition("com.vmware.vapi.std.introspection.operation.info", fields);
      NOT_FOUND_ERROR_INFO_DEF = StandardDataFactory.createStandardErrorDefinition("com.vmware.vapi.std.errors.not_found");
   }

   private static class DefinitionVisitorImpl implements DefinitionVisitor {
      private DataValue value;

      private DefinitionVisitorImpl() {
      }

      public DataValue getValue() {
         return this.value;
      }

      public void visit(VoidDefinition def) {
         this.value = buildDataDefWithType(def.getType());
      }

      public void visit(BooleanDefinition def) {
         this.value = buildDataDefWithType(def.getType());
      }

      public void visit(IntegerDefinition def) {
         this.value = buildDataDefWithType(def.getType());
      }

      public void visit(DoubleDefinition def) {
         this.value = buildDataDefWithType(def.getType());
      }

      public void visit(StringDefinition def) {
         this.value = buildDataDefWithType(def.getType());
      }

      public void visit(BlobDefinition def) {
         this.value = buildDataDefWithType(def.getType());
      }

      public void visit(OpaqueDefinition def) {
         this.value = buildDataDefWithType(def.getType());
      }

      public void visit(SecretDefinition def) {
         this.value = buildDataDefWithType(def.getType());
      }

      public void visit(DynamicStructDefinition def) {
         this.value = buildDataDefWithType(def.getType());
      }

      public void visit(AnyErrorDefinition def) {
         this.value = buildDataDefWithType(def.getType());
      }

      public void visit(OptionalDefinition def) {
         this.value = buildDataDefWithElement(def.getType(), def.getElementType());
      }

      public void visit(ListDefinition def) {
         this.value = buildDataDefWithElement(def.getType(), def.getElementType());
      }

      public void visit(StructRefDefinition def) {
         this.value = buildDataDefWithName(def.getType(), def.getName());
      }

      public void visit(StructDefinition def) {
         this.value = buildDataDefWithFields(def);
      }

      private static StructValue buildDataDefWithType(DataType type) {
         StructValue struct = new StructValue("com.vmware.vapi.std.introspection.operation.data_definition");
         struct.setField("type", IntrospectionDataFactory.typeToString(type));
         struct.setField("name", (DataValue)OptionalValue.UNSET);
         struct.setField("element_definition", (DataValue)OptionalValue.UNSET);
         struct.setField("fields", (DataValue)OptionalValue.UNSET);
         return struct;
      }

      private static StructValue buildDataDefWithName(DataType type, String name) {
         StructValue struct = buildDataDefWithType(type);
         struct.setField("name", (DataValue)(new OptionalValue(name)));
         return struct;
      }

      private static StructValue buildDataDefWithElement(DataType type, DataDefinition elementDef) {
         StructValue struct = buildDataDefWithType(type);
         DataValue elementDefValue = IntrospectionDataFactory.toDataDefinition(elementDef);
         struct.setField("element_definition", (DataValue)(new OptionalValue(elementDefValue)));
         return struct;
      }

      private static StructValue buildDataDefWithFields(StructDefinition def) {
         StructValue struct = buildDataDefWithName(def.getType(), def.getName());
         ListValue list = new ListValue();
         Iterator i$ = def.getFieldNames().iterator();

         while(i$.hasNext()) {
            String fieldName = (String)i$.next();
            DataDefinition fieldDef = def.getField(fieldName);
            StructValue mapEntryStruct = IntrospectionDataFactory.DATA_DEFINITION_FIELDS_MAP_DEF.newInstance();
            mapEntryStruct.setField("key", fieldName);
            mapEntryStruct.setField("value", IntrospectionDataFactory.toDataDefinition(fieldDef));
            list.add(mapEntryStruct);
         }

         struct.setField("fields", (DataValue)(new OptionalValue(list)));
         return struct;
      }

      // $FF: synthetic method
      DefinitionVisitorImpl(Object x0) {
         this();
      }
   }
}

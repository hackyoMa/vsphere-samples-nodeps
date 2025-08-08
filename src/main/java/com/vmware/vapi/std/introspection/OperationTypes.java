package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface OperationTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private OperationTypes.DataDefinition inputDefinition;
      private OperationTypes.DataDefinition outputDefinition;
      private List<OperationTypes.DataDefinition> errorDefinitions;
      protected final StructValue __dynamicStructureFields;

      public Info(OperationTypes.DataDefinition inputDefinition, OperationTypes.DataDefinition outputDefinition, List<OperationTypes.DataDefinition> errorDefinitions) {
         this(createEmptyStructValue(), inputDefinition, outputDefinition, errorDefinitions);
      }

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      protected Info(StructValue __dynamicStructureFields, OperationTypes.DataDefinition inputDefinition, OperationTypes.DataDefinition outputDefinition, List<OperationTypes.DataDefinition> errorDefinitions) {
         this(__dynamicStructureFields);
         this.inputDefinition = inputDefinition;
         this.outputDefinition = outputDefinition;
         this.errorDefinitions = errorDefinitions;
      }

      public OperationTypes.DataDefinition getInputDefinition() {
         return this.inputDefinition;
      }

      public void setInputDefinition(OperationTypes.DataDefinition inputDefinition) {
         this.inputDefinition = inputDefinition;
      }

      public OperationTypes.DataDefinition getOutputDefinition() {
         return this.outputDefinition;
      }

      public void setOutputDefinition(OperationTypes.DataDefinition outputDefinition) {
         this.outputDefinition = outputDefinition;
      }

      public List<OperationTypes.DataDefinition> getErrorDefinitions() {
         return this.errorDefinitions;
      }

      public void setErrorDefinitions(List<OperationTypes.DataDefinition> errorDefinitions) {
         this.errorDefinitions = errorDefinitions;
      }

      public StructType _getType() {
         return OperationDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("input_definition", BindingsUtil.toDataValue(this.inputDefinition, this._getType().getField("input_definition")));
         structValue.setField("output_definition", BindingsUtil.toDataValue(this.outputDefinition, this._getType().getField("output_definition")));
         structValue.setField("error_definitions", BindingsUtil.toDataValue(this.errorDefinitions, this._getType().getField("error_definitions")));
      }

      public void _validate() {
         this._getType().validate(this._getDataValue());
      }

      public boolean equals(Object obj) {
         return BindingsUtil.areEqual(this, obj);
      }

      public int hashCode() {
         return BindingsUtil.computeHashCode(this);
      }

      public String toString() {
         return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
      }

      public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
         return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
      }

      public <T extends Structure> T _convertTo(Class<T> clazz) {
         return BindingsUtil.convertTo(this, clazz);
      }

      public void _setDynamicField(String fieldName, DataValue fieldValue) {
         if (this._getType().getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure contains static field with name " + fieldName);
         } else {
            this.__dynamicStructureFields.setField(fieldName, fieldValue);
         }
      }

      public DataValue _getDynamicField(String fieldName) {
         if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
         } else {
            return this.__dynamicStructureFields.getField(fieldName);
         }
      }

      public Set<String> _getDynamicFieldNames() {
         return this.__dynamicStructureFields.getFieldNames();
      }

      public static StructType _getClassType() {
         return OperationDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static OperationTypes.Info _newInstance(StructValue structValue) {
         return new OperationTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(OperationDefinitions.info.getName());
      }

      public static final class Builder {
         private OperationTypes.DataDefinition inputDefinition;
         private OperationTypes.DataDefinition outputDefinition;
         private List<OperationTypes.DataDefinition> errorDefinitions;

         public Builder(OperationTypes.DataDefinition inputDefinition, OperationTypes.DataDefinition outputDefinition, List<OperationTypes.DataDefinition> errorDefinitions) {
            this.inputDefinition = inputDefinition;
            this.outputDefinition = outputDefinition;
            this.errorDefinitions = errorDefinitions;
         }

         public OperationTypes.Info build() {
            OperationTypes.Info result = new OperationTypes.Info();
            result.setInputDefinition(this.inputDefinition);
            result.setOutputDefinition(this.outputDefinition);
            result.setErrorDefinitions(this.errorDefinitions);
            return result;
         }
      }
   }

   public static final class DataDefinition implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private OperationTypes.DataDefinition.DataType type;
      private OperationTypes.DataDefinition elementDefinition;
      private String name;
      private Map<String, OperationTypes.DataDefinition> fields;
      protected final StructValue __dynamicStructureFields;

      public DataDefinition(OperationTypes.DataDefinition.DataType type, OperationTypes.DataDefinition elementDefinition, String name, Map<String, OperationTypes.DataDefinition> fields) {
         this(createEmptyStructValue(), type, elementDefinition, name, fields);
      }

      public DataDefinition() {
         this(createEmptyStructValue());
      }

      protected DataDefinition(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      protected DataDefinition(StructValue __dynamicStructureFields, OperationTypes.DataDefinition.DataType type, OperationTypes.DataDefinition elementDefinition, String name, Map<String, OperationTypes.DataDefinition> fields) {
         this(__dynamicStructureFields);
         this.type = type;
         this.elementDefinition = elementDefinition;
         this.name = name;
         this.fields = fields;
      }

      public OperationTypes.DataDefinition.DataType getType() {
         return this.type;
      }

      public void setType(OperationTypes.DataDefinition.DataType type) {
         this.type = type;
      }

      public OperationTypes.DataDefinition getElementDefinition() {
         return this.elementDefinition;
      }

      public void setElementDefinition(OperationTypes.DataDefinition elementDefinition) {
         this.elementDefinition = elementDefinition;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public Map<String, OperationTypes.DataDefinition> getFields() {
         return this.fields;
      }

      public void setFields(Map<String, OperationTypes.DataDefinition> fields) {
         this.fields = fields;
      }

      public StructType _getType() {
         return OperationDefinitions.dataDefinition;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("element_definition", BindingsUtil.toDataValue(this.elementDefinition, this._getType().getField("element_definition")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("fields", BindingsUtil.toDataValue(this.fields, this._getType().getField("fields")));
      }

      public void _validate() {
         this._getType().validate(this._getDataValue());
      }

      public boolean equals(Object obj) {
         return BindingsUtil.areEqual(this, obj);
      }

      public int hashCode() {
         return BindingsUtil.computeHashCode(this);
      }

      public String toString() {
         return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
      }

      public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
         return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
      }

      public <T extends Structure> T _convertTo(Class<T> clazz) {
         return BindingsUtil.convertTo(this, clazz);
      }

      public void _setDynamicField(String fieldName, DataValue fieldValue) {
         if (this._getType().getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure contains static field with name " + fieldName);
         } else {
            this.__dynamicStructureFields.setField(fieldName, fieldValue);
         }
      }

      public DataValue _getDynamicField(String fieldName) {
         if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
         } else {
            return this.__dynamicStructureFields.getField(fieldName);
         }
      }

      public Set<String> _getDynamicFieldNames() {
         return this.__dynamicStructureFields.getFieldNames();
      }

      public static StructType _getClassType() {
         return OperationDefinitions.dataDefinition;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static OperationTypes.DataDefinition _newInstance(StructValue structValue) {
         return new OperationTypes.DataDefinition(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(OperationDefinitions.dataDefinition.getName());
      }

      public static final class Builder {
         private OperationTypes.DataDefinition.DataType type;
         private OperationTypes.DataDefinition elementDefinition;
         private String name;
         private Map<String, OperationTypes.DataDefinition> fields;

         public Builder(OperationTypes.DataDefinition.DataType type) {
            this.type = type;
         }

         public OperationTypes.DataDefinition.Builder setElementDefinition(OperationTypes.DataDefinition elementDefinition) {
            this.elementDefinition = elementDefinition;
            return this;
         }

         public OperationTypes.DataDefinition.Builder setName(String name) {
            this.name = name;
            return this;
         }

         public OperationTypes.DataDefinition.Builder setFields(Map<String, OperationTypes.DataDefinition> fields) {
            this.fields = fields;
            return this;
         }

         public OperationTypes.DataDefinition build() {
            OperationTypes.DataDefinition result = new OperationTypes.DataDefinition();
            result.setType(this.type);
            result.setElementDefinition(this.elementDefinition);
            result.setName(this.name);
            result.setFields(this.fields);
            return result;
         }
      }

      public static final class DataType extends ApiEnumeration<OperationTypes.DataDefinition.DataType> {
         public static final OperationTypes.DataDefinition.DataType BINARY = new OperationTypes.DataDefinition.DataType("BINARY");
         public static final OperationTypes.DataDefinition.DataType BOOLEAN = new OperationTypes.DataDefinition.DataType("BOOLEAN");
         public static final OperationTypes.DataDefinition.DataType DOUBLE = new OperationTypes.DataDefinition.DataType("DOUBLE");
         public static final OperationTypes.DataDefinition.DataType DYNAMIC_STRUCTURE = new OperationTypes.DataDefinition.DataType("DYNAMIC_STRUCTURE");
         public static final OperationTypes.DataDefinition.DataType ERROR = new OperationTypes.DataDefinition.DataType("ERROR");
         public static final OperationTypes.DataDefinition.DataType ANY_ERROR = new OperationTypes.DataDefinition.DataType("ANY_ERROR");
         public static final OperationTypes.DataDefinition.DataType LIST = new OperationTypes.DataDefinition.DataType("LIST");
         public static final OperationTypes.DataDefinition.DataType LONG = new OperationTypes.DataDefinition.DataType("LONG");
         public static final OperationTypes.DataDefinition.DataType OPAQUE = new OperationTypes.DataDefinition.DataType("OPAQUE");
         public static final OperationTypes.DataDefinition.DataType OPTIONAL = new OperationTypes.DataDefinition.DataType("OPTIONAL");
         public static final OperationTypes.DataDefinition.DataType SECRET = new OperationTypes.DataDefinition.DataType("SECRET");
         public static final OperationTypes.DataDefinition.DataType STRING = new OperationTypes.DataDefinition.DataType("STRING");
         public static final OperationTypes.DataDefinition.DataType STRUCTURE = new OperationTypes.DataDefinition.DataType("STRUCTURE");
         public static final OperationTypes.DataDefinition.DataType STRUCTURE_REF = new OperationTypes.DataDefinition.DataType("STRUCTURE_REF");
         public static final OperationTypes.DataDefinition.DataType VOID = new OperationTypes.DataDefinition.DataType("VOID");
         private static final long serialVersionUID = 1L;
         private static final OperationTypes.DataDefinition.DataType[] $VALUES;
         private static final Map<String, OperationTypes.DataDefinition.DataType> $NAME_TO_VALUE_MAP;

         private DataType() {
            super(OperationTypes.DataDefinition.DataType.Values._UNKNOWN.name());
         }

         private DataType(String name) {
            super(name);
         }

         public static OperationTypes.DataDefinition.DataType[] values() {
            return (OperationTypes.DataDefinition.DataType[])$VALUES.clone();
         }

         public static OperationTypes.DataDefinition.DataType valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               OperationTypes.DataDefinition.DataType predefined = (OperationTypes.DataDefinition.DataType)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new OperationTypes.DataDefinition.DataType(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == OperationTypes.DataDefinition.DataType.Values._UNKNOWN;
         }

         public OperationTypes.DataDefinition.DataType.Values getEnumValue() {
            try {
               return OperationTypes.DataDefinition.DataType.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return OperationTypes.DataDefinition.DataType.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new OperationTypes.DataDefinition.DataType[]{BINARY, BOOLEAN, DOUBLE, DYNAMIC_STRUCTURE, ERROR, ANY_ERROR, LIST, LONG, OPAQUE, OPTIONAL, SECRET, STRING, STRUCTURE, STRUCTURE_REF, VOID};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            BINARY,
            BOOLEAN,
            DOUBLE,
            DYNAMIC_STRUCTURE,
            ERROR,
            ANY_ERROR,
            LIST,
            LONG,
            OPAQUE,
            OPTIONAL,
            SECRET,
            STRING,
            STRUCTURE,
            STRUCTURE_REF,
            VOID,
            _UNKNOWN;
         }
      }
   }
}

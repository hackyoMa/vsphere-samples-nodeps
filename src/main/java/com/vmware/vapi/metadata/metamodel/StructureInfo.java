package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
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

public final class StructureInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String name;
   private StructureInfo.Type type;
   private Map<String, EnumerationInfo> enumerations;
   private Map<String, ConstantInfo> constants;
   private List<FieldInfo> fields;
   private Map<String, ElementMap> metadata;
   private String documentation;
   protected final StructValue __dynamicStructureFields;

   public StructureInfo() {
      this(createEmptyStructValue());
   }

   protected StructureInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public StructureInfo.Type getType() {
      return this.type;
   }

   public void setType(StructureInfo.Type type) {
      this.type = type;
   }

   public Map<String, EnumerationInfo> getEnumerations() {
      return this.enumerations;
   }

   public void setEnumerations(Map<String, EnumerationInfo> enumerations) {
      this.enumerations = enumerations;
   }

   public Map<String, ConstantInfo> getConstants() {
      return this.constants;
   }

   public void setConstants(Map<String, ConstantInfo> constants) {
      this.constants = constants;
   }

   public List<FieldInfo> getFields() {
      return this.fields;
   }

   public void setFields(List<FieldInfo> fields) {
      this.fields = fields;
   }

   public Map<String, ElementMap> getMetadata() {
      return this.metadata;
   }

   public void setMetadata(Map<String, ElementMap> metadata) {
      this.metadata = metadata;
   }

   public String getDocumentation() {
      return this.documentation;
   }

   public void setDocumentation(String documentation) {
      this.documentation = documentation;
   }

   public StructType _getType() {
      return StructDefinitions.structureInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("enumerations", BindingsUtil.toDataValue(this.enumerations, this._getType().getField("enumerations")));
      structValue.setField("constants", BindingsUtil.toDataValue(this.constants, this._getType().getField("constants")));
      structValue.setField("fields", BindingsUtil.toDataValue(this.fields, this._getType().getField("fields")));
      structValue.setField("metadata", BindingsUtil.toDataValue(this.metadata, this._getType().getField("metadata")));
      structValue.setField("documentation", BindingsUtil.toDataValue(this.documentation, this._getType().getField("documentation")));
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

   public boolean _hasTypeNameOf(Class<? extends com.vmware.vapi.bindings.Structure> clazz) {
      return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
   }

   public <T extends com.vmware.vapi.bindings.Structure> T _convertTo(Class<T> clazz) {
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
      return StructDefinitions.structureInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static StructureInfo _newInstance(StructValue structValue) {
      return new StructureInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.structureInfo.getName());
   }

   public static final class Builder {
      private String name;
      private StructureInfo.Type type;
      private Map<String, EnumerationInfo> enumerations;
      private Map<String, ConstantInfo> constants;
      private List<FieldInfo> fields;
      private Map<String, ElementMap> metadata;
      private String documentation;

      public Builder(String name, StructureInfo.Type type, Map<String, EnumerationInfo> enumerations, Map<String, ConstantInfo> constants, List<FieldInfo> fields, Map<String, ElementMap> metadata, String documentation) {
         this.name = name;
         this.type = type;
         this.enumerations = enumerations;
         this.constants = constants;
         this.fields = fields;
         this.metadata = metadata;
         this.documentation = documentation;
      }

      public StructureInfo build() {
         StructureInfo result = new StructureInfo();
         result.setName(this.name);
         result.setType(this.type);
         result.setEnumerations(this.enumerations);
         result.setConstants(this.constants);
         result.setFields(this.fields);
         result.setMetadata(this.metadata);
         result.setDocumentation(this.documentation);
         return result;
      }
   }

   public static final class Type extends ApiEnumeration<StructureInfo.Type> {
      public static final StructureInfo.Type STRUCTURE = new StructureInfo.Type("STRUCTURE");
      public static final StructureInfo.Type ERROR = new StructureInfo.Type("ERROR");
      private static final long serialVersionUID = 1L;
      private static final StructureInfo.Type[] $VALUES;
      private static final Map<String, StructureInfo.Type> $NAME_TO_VALUE_MAP;

      private Type() {
         super(StructureInfo.Type.Values._UNKNOWN.name());
      }

      private Type(String name) {
         super(name);
      }

      public static StructureInfo.Type[] values() {
         return (StructureInfo.Type[])$VALUES.clone();
      }

      public static StructureInfo.Type valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            StructureInfo.Type predefined = (StructureInfo.Type)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new StructureInfo.Type(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == StructureInfo.Type.Values._UNKNOWN;
      }

      public StructureInfo.Type.Values getEnumValue() {
         try {
            return StructureInfo.Type.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return StructureInfo.Type.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new StructureInfo.Type[]{STRUCTURE, ERROR};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         STRUCTURE,
         ERROR,
         _UNKNOWN;
      }
   }
}

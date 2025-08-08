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

public final class ElementValue implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private ElementValue.Type type;
   private Long longValue;
   private String stringValue;
   private List<String> listValue;
   private String structureId;
   private List<String> structureIds;
   protected final StructValue __dynamicStructureFields;

   public ElementValue() {
      this(createEmptyStructValue());
   }

   protected ElementValue(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public ElementValue.Type getType() {
      return this.type;
   }

   public void setType(ElementValue.Type type) {
      this.type = type;
   }

   public Long getLongValue() {
      return this.longValue;
   }

   public void setLongValue(Long longValue) {
      this.longValue = longValue;
   }

   public String getStringValue() {
      return this.stringValue;
   }

   public void setStringValue(String stringValue) {
      this.stringValue = stringValue;
   }

   public List<String> getListValue() {
      return this.listValue;
   }

   public void setListValue(List<String> listValue) {
      this.listValue = listValue;
   }

   public String getStructureId() {
      return this.structureId;
   }

   public void setStructureId(String structureId) {
      this.structureId = structureId;
   }

   public List<String> getStructureIds() {
      return this.structureIds;
   }

   public void setStructureIds(List<String> structureIds) {
      this.structureIds = structureIds;
   }

   public StructType _getType() {
      return StructDefinitions.elementValue;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("long_value", BindingsUtil.toDataValue(this.longValue, this._getType().getField("long_value")));
      structValue.setField("string_value", BindingsUtil.toDataValue(this.stringValue, this._getType().getField("string_value")));
      structValue.setField("list_value", BindingsUtil.toDataValue(this.listValue, this._getType().getField("list_value")));
      structValue.setField("structure_id", BindingsUtil.toDataValue(this.structureId, this._getType().getField("structure_id")));
      structValue.setField("structure_ids", BindingsUtil.toDataValue(this.structureIds, this._getType().getField("structure_ids")));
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
      return StructDefinitions.elementValue;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ElementValue _newInstance(StructValue structValue) {
      return new ElementValue(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.elementValue.getName());
   }

   public static final class Builder {
      private ElementValue.Type type;
      private Long longValue;
      private String stringValue;
      private List<String> listValue;
      private String structureId;
      private List<String> structureIds;

      public Builder(ElementValue.Type type) {
         this.type = type;
      }

      public ElementValue.Builder setLongValue(Long longValue) {
         this.longValue = longValue;
         return this;
      }

      public ElementValue.Builder setStringValue(String stringValue) {
         this.stringValue = stringValue;
         return this;
      }

      public ElementValue.Builder setListValue(List<String> listValue) {
         this.listValue = listValue;
         return this;
      }

      public ElementValue.Builder setStructureId(String structureId) {
         this.structureId = structureId;
         return this;
      }

      public ElementValue.Builder setStructureIds(List<String> structureIds) {
         this.structureIds = structureIds;
         return this;
      }

      public ElementValue build() {
         ElementValue result = new ElementValue();
         result.setType(this.type);
         result.setLongValue(this.longValue);
         result.setStringValue(this.stringValue);
         result.setListValue(this.listValue);
         result.setStructureId(this.structureId);
         result.setStructureIds(this.structureIds);
         return result;
      }
   }

   public static final class Type extends ApiEnumeration<ElementValue.Type> {
      public static final ElementValue.Type LONG = new ElementValue.Type("LONG");
      public static final ElementValue.Type STRING = new ElementValue.Type("STRING");
      public static final ElementValue.Type STRING_LIST = new ElementValue.Type("STRING_LIST");
      public static final ElementValue.Type STRUCTURE_REFERENCE = new ElementValue.Type("STRUCTURE_REFERENCE");
      public static final ElementValue.Type STRUCTURE_REFERENCE_LIST = new ElementValue.Type("STRUCTURE_REFERENCE_LIST");
      private static final long serialVersionUID = 1L;
      private static final ElementValue.Type[] $VALUES;
      private static final Map<String, ElementValue.Type> $NAME_TO_VALUE_MAP;

      private Type() {
         super(ElementValue.Type.Values._UNKNOWN.name());
      }

      private Type(String name) {
         super(name);
      }

      public static ElementValue.Type[] values() {
         return (ElementValue.Type[])$VALUES.clone();
      }

      public static ElementValue.Type valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ElementValue.Type predefined = (ElementValue.Type)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ElementValue.Type(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ElementValue.Type.Values._UNKNOWN;
      }

      public ElementValue.Type.Values getEnumValue() {
         try {
            return ElementValue.Type.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ElementValue.Type.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ElementValue.Type[]{LONG, STRING, STRING_LIST, STRUCTURE_REFERENCE, STRUCTURE_REFERENCE_LIST};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         LONG,
         STRING,
         STRING_LIST,
         STRUCTURE_REFERENCE,
         STRUCTURE_REFERENCE_LIST,
         _UNKNOWN;
      }
   }
}

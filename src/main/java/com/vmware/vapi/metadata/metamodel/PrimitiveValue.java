package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class PrimitiveValue implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private PrimitiveValue.Type type;
   private Boolean booleanValue;
   private Double doubleValue;
   private Long longValue;
   private String stringValue;
   protected final StructValue __dynamicStructureFields;

   public PrimitiveValue() {
      this(createEmptyStructValue());
   }

   protected PrimitiveValue(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public PrimitiveValue.Type getType() {
      return this.type;
   }

   public void setType(PrimitiveValue.Type type) {
      this.type = type;
   }

   public Boolean getBooleanValue() {
      return this.booleanValue;
   }

   public void setBooleanValue(Boolean booleanValue) {
      this.booleanValue = booleanValue;
   }

   public Double getDoubleValue() {
      return this.doubleValue;
   }

   public void setDoubleValue(Double doubleValue) {
      this.doubleValue = doubleValue;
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

   public StructType _getType() {
      return StructDefinitions.primitiveValue;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("boolean_value", BindingsUtil.toDataValue(this.booleanValue, this._getType().getField("boolean_value")));
      structValue.setField("double_value", BindingsUtil.toDataValue(this.doubleValue, this._getType().getField("double_value")));
      structValue.setField("long_value", BindingsUtil.toDataValue(this.longValue, this._getType().getField("long_value")));
      structValue.setField("string_value", BindingsUtil.toDataValue(this.stringValue, this._getType().getField("string_value")));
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
      return StructDefinitions.primitiveValue;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static PrimitiveValue _newInstance(StructValue structValue) {
      return new PrimitiveValue(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.primitiveValue.getName());
   }

   public static final class Builder {
      private PrimitiveValue.Type type;
      private Boolean booleanValue;
      private Double doubleValue;
      private Long longValue;
      private String stringValue;

      public Builder(PrimitiveValue.Type type) {
         this.type = type;
      }

      public PrimitiveValue.Builder setBooleanValue(Boolean booleanValue) {
         this.booleanValue = booleanValue;
         return this;
      }

      public PrimitiveValue.Builder setDoubleValue(Double doubleValue) {
         this.doubleValue = doubleValue;
         return this;
      }

      public PrimitiveValue.Builder setLongValue(Long longValue) {
         this.longValue = longValue;
         return this;
      }

      public PrimitiveValue.Builder setStringValue(String stringValue) {
         this.stringValue = stringValue;
         return this;
      }

      public PrimitiveValue build() {
         PrimitiveValue result = new PrimitiveValue();
         result.setType(this.type);
         result.setBooleanValue(this.booleanValue);
         result.setDoubleValue(this.doubleValue);
         result.setLongValue(this.longValue);
         result.setStringValue(this.stringValue);
         return result;
      }
   }

   public static final class Type extends ApiEnumeration<PrimitiveValue.Type> {
      public static final PrimitiveValue.Type BOOLEAN = new PrimitiveValue.Type("BOOLEAN");
      public static final PrimitiveValue.Type DOUBLE = new PrimitiveValue.Type("DOUBLE");
      public static final PrimitiveValue.Type LONG = new PrimitiveValue.Type("LONG");
      public static final PrimitiveValue.Type STRING = new PrimitiveValue.Type("STRING");
      private static final long serialVersionUID = 1L;
      private static final PrimitiveValue.Type[] $VALUES;
      private static final Map<String, PrimitiveValue.Type> $NAME_TO_VALUE_MAP;

      private Type() {
         super(PrimitiveValue.Type.Values._UNKNOWN.name());
      }

      private Type(String name) {
         super(name);
      }

      public static PrimitiveValue.Type[] values() {
         return (PrimitiveValue.Type[])$VALUES.clone();
      }

      public static PrimitiveValue.Type valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            PrimitiveValue.Type predefined = (PrimitiveValue.Type)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new PrimitiveValue.Type(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == PrimitiveValue.Type.Values._UNKNOWN;
      }

      public PrimitiveValue.Type.Values getEnumValue() {
         try {
            return PrimitiveValue.Type.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return PrimitiveValue.Type.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new PrimitiveValue.Type[]{BOOLEAN, DOUBLE, LONG, STRING};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         BOOLEAN,
         DOUBLE,
         LONG,
         STRING,
         _UNKNOWN;
      }
   }
}

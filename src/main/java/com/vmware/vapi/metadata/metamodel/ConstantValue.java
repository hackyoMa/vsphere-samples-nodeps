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

public final class ConstantValue implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private ConstantValue.Category category;
   private PrimitiveValue primitiveValue;
   private List<PrimitiveValue> listValue;
   protected final StructValue __dynamicStructureFields;

   public ConstantValue() {
      this(createEmptyStructValue());
   }

   protected ConstantValue(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public ConstantValue.Category getCategory() {
      return this.category;
   }

   public void setCategory(ConstantValue.Category category) {
      this.category = category;
   }

   public PrimitiveValue getPrimitiveValue() {
      return this.primitiveValue;
   }

   public void setPrimitiveValue(PrimitiveValue primitiveValue) {
      this.primitiveValue = primitiveValue;
   }

   public List<PrimitiveValue> getListValue() {
      return this.listValue;
   }

   public void setListValue(List<PrimitiveValue> listValue) {
      this.listValue = listValue;
   }

   public StructType _getType() {
      return StructDefinitions.constantValue;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("category", BindingsUtil.toDataValue(this.category, this._getType().getField("category")));
      structValue.setField("primitive_value", BindingsUtil.toDataValue(this.primitiveValue, this._getType().getField("primitive_value")));
      structValue.setField("list_value", BindingsUtil.toDataValue(this.listValue, this._getType().getField("list_value")));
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
      return StructDefinitions.constantValue;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ConstantValue _newInstance(StructValue structValue) {
      return new ConstantValue(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.constantValue.getName());
   }

   public static final class Builder {
      private ConstantValue.Category category;
      private PrimitiveValue primitiveValue;
      private List<PrimitiveValue> listValue;

      public Builder(ConstantValue.Category category) {
         this.category = category;
      }

      public ConstantValue.Builder setPrimitiveValue(PrimitiveValue primitiveValue) {
         this.primitiveValue = primitiveValue;
         return this;
      }

      public ConstantValue.Builder setListValue(List<PrimitiveValue> listValue) {
         this.listValue = listValue;
         return this;
      }

      public ConstantValue build() {
         ConstantValue result = new ConstantValue();
         result.setCategory(this.category);
         result.setPrimitiveValue(this.primitiveValue);
         result.setListValue(this.listValue);
         return result;
      }
   }

   public static final class Category extends ApiEnumeration<ConstantValue.Category> {
      public static final ConstantValue.Category PRIMITIVE = new ConstantValue.Category("PRIMITIVE");
      public static final ConstantValue.Category LIST = new ConstantValue.Category("LIST");
      private static final long serialVersionUID = 1L;
      private static final ConstantValue.Category[] $VALUES;
      private static final Map<String, ConstantValue.Category> $NAME_TO_VALUE_MAP;

      private Category() {
         super(ConstantValue.Category.Values._UNKNOWN.name());
      }

      private Category(String name) {
         super(name);
      }

      public static ConstantValue.Category[] values() {
         return (ConstantValue.Category[])$VALUES.clone();
      }

      public static ConstantValue.Category valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ConstantValue.Category predefined = (ConstantValue.Category)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ConstantValue.Category(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ConstantValue.Category.Values._UNKNOWN;
      }

      public ConstantValue.Category.Values getEnumValue() {
         try {
            return ConstantValue.Category.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ConstantValue.Category.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ConstantValue.Category[]{PRIMITIVE, LIST};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         PRIMITIVE,
         LIST,
         _UNKNOWN;
      }
   }
}

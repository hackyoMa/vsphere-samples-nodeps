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

public final class GenericInstantiation implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private GenericInstantiation.GenericType genericType;
   private Type elementType;
   private Type mapKeyType;
   private Type mapValueType;
   protected final StructValue __dynamicStructureFields;

   public GenericInstantiation() {
      this(createEmptyStructValue());
   }

   protected GenericInstantiation(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public GenericInstantiation.GenericType getGenericType() {
      return this.genericType;
   }

   public void setGenericType(GenericInstantiation.GenericType genericType) {
      this.genericType = genericType;
   }

   public Type getElementType() {
      return this.elementType;
   }

   public void setElementType(Type elementType) {
      this.elementType = elementType;
   }

   public Type getMapKeyType() {
      return this.mapKeyType;
   }

   public void setMapKeyType(Type mapKeyType) {
      this.mapKeyType = mapKeyType;
   }

   public Type getMapValueType() {
      return this.mapValueType;
   }

   public void setMapValueType(Type mapValueType) {
      this.mapValueType = mapValueType;
   }

   public StructType _getType() {
      return StructDefinitions.genericInstantiation;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("generic_type", BindingsUtil.toDataValue(this.genericType, this._getType().getField("generic_type")));
      structValue.setField("element_type", BindingsUtil.toDataValue(this.elementType, this._getType().getField("element_type")));
      structValue.setField("map_key_type", BindingsUtil.toDataValue(this.mapKeyType, this._getType().getField("map_key_type")));
      structValue.setField("map_value_type", BindingsUtil.toDataValue(this.mapValueType, this._getType().getField("map_value_type")));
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
      return StructDefinitions.genericInstantiation;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static GenericInstantiation _newInstance(StructValue structValue) {
      return new GenericInstantiation(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.genericInstantiation.getName());
   }

   public static final class Builder {
      private GenericInstantiation.GenericType genericType;
      private Type elementType;
      private Type mapKeyType;
      private Type mapValueType;

      public Builder(GenericInstantiation.GenericType genericType) {
         this.genericType = genericType;
      }

      public GenericInstantiation.Builder setElementType(Type elementType) {
         this.elementType = elementType;
         return this;
      }

      public GenericInstantiation.Builder setMapKeyType(Type mapKeyType) {
         this.mapKeyType = mapKeyType;
         return this;
      }

      public GenericInstantiation.Builder setMapValueType(Type mapValueType) {
         this.mapValueType = mapValueType;
         return this;
      }

      public GenericInstantiation build() {
         GenericInstantiation result = new GenericInstantiation();
         result.setGenericType(this.genericType);
         result.setElementType(this.elementType);
         result.setMapKeyType(this.mapKeyType);
         result.setMapValueType(this.mapValueType);
         return result;
      }
   }

   public static final class GenericType extends ApiEnumeration<GenericInstantiation.GenericType> {
      public static final GenericInstantiation.GenericType LIST = new GenericInstantiation.GenericType("LIST");
      public static final GenericInstantiation.GenericType MAP = new GenericInstantiation.GenericType("MAP");
      public static final GenericInstantiation.GenericType OPTIONAL = new GenericInstantiation.GenericType("OPTIONAL");
      public static final GenericInstantiation.GenericType SET = new GenericInstantiation.GenericType("SET");
      private static final long serialVersionUID = 1L;
      private static final GenericInstantiation.GenericType[] $VALUES;
      private static final Map<String, GenericInstantiation.GenericType> $NAME_TO_VALUE_MAP;

      private GenericType() {
         super(GenericInstantiation.GenericType.Values._UNKNOWN.name());
      }

      private GenericType(String name) {
         super(name);
      }

      public static GenericInstantiation.GenericType[] values() {
         return (GenericInstantiation.GenericType[])$VALUES.clone();
      }

      public static GenericInstantiation.GenericType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            GenericInstantiation.GenericType predefined = (GenericInstantiation.GenericType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new GenericInstantiation.GenericType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == GenericInstantiation.GenericType.Values._UNKNOWN;
      }

      public GenericInstantiation.GenericType.Values getEnumValue() {
         try {
            return GenericInstantiation.GenericType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return GenericInstantiation.GenericType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new GenericInstantiation.GenericType[]{LIST, MAP, OPTIONAL, SET};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         LIST,
         MAP,
         OPTIONAL,
         SET,
         _UNKNOWN;
      }
   }
}

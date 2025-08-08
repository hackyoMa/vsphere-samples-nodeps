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

public final class Type implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Type.Category category;
   private Type.BuiltinType builtinType;
   private UserDefinedType userDefinedType;
   private GenericInstantiation genericInstantiation;
   protected final StructValue __dynamicStructureFields;

   public Type() {
      this(createEmptyStructValue());
   }

   protected Type(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Type.Category getCategory() {
      return this.category;
   }

   public void setCategory(Type.Category category) {
      this.category = category;
   }

   public Type.BuiltinType getBuiltinType() {
      return this.builtinType;
   }

   public void setBuiltinType(Type.BuiltinType builtinType) {
      this.builtinType = builtinType;
   }

   public UserDefinedType getUserDefinedType() {
      return this.userDefinedType;
   }

   public void setUserDefinedType(UserDefinedType userDefinedType) {
      this.userDefinedType = userDefinedType;
   }

   public GenericInstantiation getGenericInstantiation() {
      return this.genericInstantiation;
   }

   public void setGenericInstantiation(GenericInstantiation genericInstantiation) {
      this.genericInstantiation = genericInstantiation;
   }

   public StructType _getType() {
      return StructDefinitions.type;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("category", BindingsUtil.toDataValue(this.category, this._getType().getField("category")));
      structValue.setField("builtin_type", BindingsUtil.toDataValue(this.builtinType, this._getType().getField("builtin_type")));
      structValue.setField("user_defined_type", BindingsUtil.toDataValue(this.userDefinedType, this._getType().getField("user_defined_type")));
      structValue.setField("generic_instantiation", BindingsUtil.toDataValue(this.genericInstantiation, this._getType().getField("generic_instantiation")));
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
      return StructDefinitions.type;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Type _newInstance(StructValue structValue) {
      return new Type(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.type.getName());
   }

   public static final class Builder {
      private Type.Category category;
      private Type.BuiltinType builtinType;
      private UserDefinedType userDefinedType;
      private GenericInstantiation genericInstantiation;

      public Builder(Type.Category category) {
         this.category = category;
      }

      public Type.Builder setBuiltinType(Type.BuiltinType builtinType) {
         this.builtinType = builtinType;
         return this;
      }

      public Type.Builder setUserDefinedType(UserDefinedType userDefinedType) {
         this.userDefinedType = userDefinedType;
         return this;
      }

      public Type.Builder setGenericInstantiation(GenericInstantiation genericInstantiation) {
         this.genericInstantiation = genericInstantiation;
         return this;
      }

      public Type build() {
         Type result = new Type();
         result.setCategory(this.category);
         result.setBuiltinType(this.builtinType);
         result.setUserDefinedType(this.userDefinedType);
         result.setGenericInstantiation(this.genericInstantiation);
         return result;
      }
   }

   public static final class BuiltinType extends ApiEnumeration<Type.BuiltinType> {
      public static final Type.BuiltinType VOID = new Type.BuiltinType("VOID");
      public static final Type.BuiltinType BOOLEAN = new Type.BuiltinType("BOOLEAN");
      public static final Type.BuiltinType LONG = new Type.BuiltinType("LONG");
      public static final Type.BuiltinType DOUBLE = new Type.BuiltinType("DOUBLE");
      public static final Type.BuiltinType STRING = new Type.BuiltinType("STRING");
      public static final Type.BuiltinType BINARY = new Type.BuiltinType("BINARY");
      public static final Type.BuiltinType SECRET = new Type.BuiltinType("SECRET");
      public static final Type.BuiltinType DATE_TIME = new Type.BuiltinType("DATE_TIME");
      public static final Type.BuiltinType ID = new Type.BuiltinType("ID");
      public static final Type.BuiltinType URI = new Type.BuiltinType("URI");
      public static final Type.BuiltinType ANY_ERROR = new Type.BuiltinType("ANY_ERROR");
      public static final Type.BuiltinType DYNAMIC_STRUCTURE = new Type.BuiltinType("DYNAMIC_STRUCTURE");
      public static final Type.BuiltinType OPAQUE = new Type.BuiltinType("OPAQUE");
      private static final long serialVersionUID = 1L;
      private static final Type.BuiltinType[] $VALUES;
      private static final Map<String, Type.BuiltinType> $NAME_TO_VALUE_MAP;

      private BuiltinType() {
         super(Type.BuiltinType.Values._UNKNOWN.name());
      }

      private BuiltinType(String name) {
         super(name);
      }

      public static Type.BuiltinType[] values() {
         return (Type.BuiltinType[])$VALUES.clone();
      }

      public static Type.BuiltinType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            Type.BuiltinType predefined = (Type.BuiltinType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new Type.BuiltinType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == Type.BuiltinType.Values._UNKNOWN;
      }

      public Type.BuiltinType.Values getEnumValue() {
         try {
            return Type.BuiltinType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return Type.BuiltinType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new Type.BuiltinType[]{VOID, BOOLEAN, LONG, DOUBLE, STRING, BINARY, SECRET, DATE_TIME, ID, URI, ANY_ERROR, DYNAMIC_STRUCTURE, OPAQUE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         VOID,
         BOOLEAN,
         LONG,
         DOUBLE,
         STRING,
         BINARY,
         SECRET,
         DATE_TIME,
         ID,
         URI,
         ANY_ERROR,
         DYNAMIC_STRUCTURE,
         OPAQUE,
         _UNKNOWN;
      }
   }

   public static final class Category extends ApiEnumeration<Type.Category> {
      public static final Type.Category BUILTIN = new Type.Category("BUILTIN");
      public static final Type.Category USER_DEFINED = new Type.Category("USER_DEFINED");
      public static final Type.Category GENERIC = new Type.Category("GENERIC");
      private static final long serialVersionUID = 1L;
      private static final Type.Category[] $VALUES;
      private static final Map<String, Type.Category> $NAME_TO_VALUE_MAP;

      private Category() {
         super(Type.Category.Values._UNKNOWN.name());
      }

      private Category(String name) {
         super(name);
      }

      public static Type.Category[] values() {
         return (Type.Category[])$VALUES.clone();
      }

      public static Type.Category valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            Type.Category predefined = (Type.Category)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new Type.Category(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == Type.Category.Values._UNKNOWN;
      }

      public Type.Category.Values getEnumValue() {
         try {
            return Type.Category.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return Type.Category.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new Type.Category[]{BUILTIN, USER_DEFINED, GENERIC};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         BUILTIN,
         USER_DEFINED,
         GENERIC,
         _UNKNOWN;
      }
   }
}

package com.vmware.vapi.internal.bindings;

import com.vmware.vapi.bindings.convert.ConverterException;
import com.vmware.vapi.bindings.type.AnyErrorType;
import com.vmware.vapi.bindings.type.BinaryType;
import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.DoubleType;
import com.vmware.vapi.bindings.type.DynamicStructType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.ErrorType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OpaqueType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SecretType;
import com.vmware.vapi.bindings.type.SetType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.TypeVisitor;
import com.vmware.vapi.bindings.type.UriType;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.BlobValue;
import com.vmware.vapi.data.BooleanValue;
import com.vmware.vapi.data.DataType;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.DoubleValue;
import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.data.IntegerValue;
import com.vmware.vapi.data.ListValue;
import com.vmware.vapi.data.OptionalValue;
import com.vmware.vapi.data.SecretValue;
import com.vmware.vapi.data.StringValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.data.VoidValue;
import com.vmware.vapi.internal.bindings.convert.ConverterFactory;
import com.vmware.vapi.internal.bindings.convert.impl.ConvertUtil;
import com.vmware.vapi.internal.bindings.convert.impl.DefaultConverterFactory;
import java.util.Iterator;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang.Validate;

public final class TypeConverterImpl implements TypeConverter {
   private final ConverterFactory converterFactory;
   private final boolean permissive;
   private final boolean reuseForValidation;

   public TypeConverterImpl() {
      this(new DefaultConverterFactory());
   }

   public TypeConverterImpl(ConverterFactory converterFactory) {
      this(converterFactory, false);
   }

   public TypeConverterImpl(boolean permissive) {
      this(new DefaultConverterFactory(), permissive);
   }

   public TypeConverterImpl(ConverterFactory converterFactory, boolean permissive, boolean reuseForValidation) {
      Validate.notNull(converterFactory);
      this.converterFactory = converterFactory;
      this.permissive = permissive;
      this.reuseForValidation = reuseForValidation;
   }

   public TypeConverterImpl(ConverterFactory converterFactory, boolean permissive) {
      this(converterFactory, permissive, false);
   }

   public <T> T convertToJava(DataValue value, Type type) {
      if (!(type instanceof OptionalType) && value == null) {
         throw new ConverterException("vapi.bindings.typeconverter.fromvalue.value.missing", new String[0]);
      } else if (type == null) {
         throw new ConverterException("vapi.bindings.typeconverter.fromvalue.type.missing", new String[0]);
      } else {
         TypeConverterImpl.ValueToJavaVisitor visitor = new TypeConverterImpl.ValueToJavaVisitor(this, value);
         type.accept(visitor);
         return visitor.getJavaObject();
      }
   }

   public DataValue convertToVapi(Object obj, Type type) {
      if (type == null) {
         throw new ConverterException("vapi.bindings.typeconverter.tovalue.type.missing", new String[0]);
      } else {
         TypeConverterImpl.JavaToValueVisitor visitor = new TypeConverterImpl.JavaToValueVisitor(this, obj);
         type.accept(visitor);
         return visitor.getValue();
      }
   }

   public TypeConverter reusableThis() {
      return this.reuseForValidation ? this : null;
   }

   private class JavaToValueVisitor implements TypeVisitor {
      private final TypeConverter typeConverter;
      private final Object obj;
      private DataValue value;

      public JavaToValueVisitor(TypeConverter typeConverter, Object obj) {
         this.typeConverter = typeConverter;
         this.obj = obj;
      }

      public DataValue getValue() {
         return this.value;
      }

      public void visit(VoidType type) {
         this.value = TypeConverterImpl.this.converterFactory.getVoidConverter().toValue(this.obj);
      }

      public void visit(BooleanType type) {
         this.value = TypeConverterImpl.this.converterFactory.getBooleanConverter().toValue(this.obj);
      }

      public void visit(IntegerType type) {
         this.value = TypeConverterImpl.this.converterFactory.getIntegerConverter().toValue(this.obj);
      }

      public void visit(DoubleType type) {
         this.value = TypeConverterImpl.this.converterFactory.getDoubleConverter().toValue(this.obj);
      }

      public void visit(StringType type) {
         this.value = TypeConverterImpl.this.converterFactory.getStringConverter().toValue(this.obj);
      }

      public void visit(BinaryType type) {
         this.value = TypeConverterImpl.this.converterFactory.getBinaryConverter().toValue(this.obj);
      }

      public void visit(SecretType type) {
         this.value = TypeConverterImpl.this.converterFactory.getSecretConverter().toValue(this.obj);
      }

      public void visit(DateTimeType type) {
         this.value = TypeConverterImpl.this.converterFactory.getDateTimeConverter().toValue(this.obj);
      }

      public void visit(UriType type) {
         this.value = TypeConverterImpl.this.converterFactory.getUriConverter().toValue(this.obj);
      }

      public void visit(OptionalType type) {
         this.value = TypeConverterImpl.this.converterFactory.getOptionalConverter().toValue(this.obj, type, this.typeConverter);
      }

      public void visit(ListType type) {
         this.value = TypeConverterImpl.this.converterFactory.getListConverter().toValue(this.obj, type, this.typeConverter);
      }

      public void visit(SetType type) {
         this.value = TypeConverterImpl.this.converterFactory.getSetConverter().toValue(this.obj, type, this.typeConverter);
      }

      public void visit(MapType type) {
         this.value = TypeConverterImpl.this.converterFactory.getMapConverter().toValue(this.obj, type, this.typeConverter);
      }

      public void visit(StructType type) {
         StructValue structValue = (StructValue)TypeConverterImpl.this.converterFactory.getStructConverter().toValue(this.obj, type, this.typeConverter);
         type.validate(structValue);
         this.value = structValue;
      }

      public void visit(OpaqueType type) {
         this.value = TypeConverterImpl.this.converterFactory.getOpaqueConverter().toValue(this.obj);
      }

      public void visit(TypeReference<? extends Type> type) {
         Type referredType = type.resolve();
         referredType.accept(this);
      }

      public void visit(EnumType type) {
         this.value = TypeConverterImpl.this.converterFactory.getEnumConverter().toValue(this.obj, type, this.typeConverter);
      }

      public void visit(ErrorType type) {
         StructValue errorValue = (StructValue)TypeConverterImpl.this.converterFactory.getErrorConverter().toValue(this.obj, type, this.typeConverter);
         type.validate(errorValue);
         this.value = errorValue;
      }

      public void visit(IdType idType) {
         this.value = TypeConverterImpl.this.converterFactory.getIdConverter().toValue(this.obj);
      }

      public void visit(DynamicStructType type) {
         this.value = TypeConverterImpl.this.converterFactory.getDynamicStructureConverter().toValue(this.obj, type, this.typeConverter);
         type.validate((StructValue)ConvertUtil.narrowType(this.value, StructValue.class), TypeConverterImpl.this.reusableThis());
      }

      public void visit(AnyErrorType type) {
         this.value = TypeConverterImpl.this.converterFactory.getAnyErrorConverter().toValue(this.obj, type, this.typeConverter);
      }
   }

   private class ValueToJavaVisitor implements TypeVisitor {
      private final TypeConverter typeConverter;
      private final DataValue value;
      private Object obj;

      ValueToJavaVisitor(TypeConverter typeConverter, DataValue value) {
         this.typeConverter = typeConverter;
         this.value = value;
      }

      <T> T getJavaObject() {
         return (T) this.obj;
      }

      public void visit(VoidType type) {
         VoidValue v = (VoidValue)ConvertUtil.narrowType(this.value, VoidValue.class);
         this.obj = TypeConverterImpl.this.converterFactory.getVoidConverter().fromValue(v);
      }

      public void visit(BooleanType type) {
         BooleanValue v = this.convertDynamically(false) ? BooleanValue.getInstance(Boolean.parseBoolean(this.getAsString(this.value))) : (BooleanValue)ConvertUtil.narrowType(this.value, BooleanValue.class);
         this.obj = TypeConverterImpl.this.converterFactory.getBooleanConverter().fromValue(v);
      }

      public void visit(IntegerType type) {
         IntegerValue v = this.convertDynamically(false) ? new IntegerValue(Long.parseLong(this.getAsString(this.value))) : (IntegerValue)ConvertUtil.narrowType(this.value, IntegerValue.class);
         this.obj = TypeConverterImpl.this.converterFactory.getIntegerConverter().fromValue(v);
      }

      public void visit(DoubleType type) {
         DoubleValue v = this.convertDynamically(false) ? new DoubleValue(Double.parseDouble(this.getAsString(this.value))) : (DoubleValue)ConvertUtil.narrowType(this.value, DoubleValue.class);
         this.obj = TypeConverterImpl.this.converterFactory.getDoubleConverter().fromValue(v);
      }

      public void visit(StringType type) {
         StringValue v = (StringValue)ConvertUtil.narrowType(this.value, StringValue.class);
         this.obj = TypeConverterImpl.this.converterFactory.getStringConverter().fromValue(v);
      }

      public void visit(BinaryType type) {
         BlobValue v = this.convertDynamically(false) ? new BlobValue(Base64.decodeBase64(this.getAsString(this.value))) : (BlobValue)ConvertUtil.narrowType(this.value, BlobValue.class);
         this.obj = TypeConverterImpl.this.converterFactory.getBinaryConverter().fromValue(v);
      }

      public void visit(SecretType type) {
         SecretValue v = this.convertDynamically(false) ? new SecretValue(this.getAsString(this.value).toCharArray()) : (SecretValue)ConvertUtil.narrowType(this.value, SecretValue.class);
         this.obj = TypeConverterImpl.this.converterFactory.getSecretConverter().fromValue(v);
      }

      public void visit(DateTimeType type) {
         StringValue v = (StringValue)ConvertUtil.narrowType(this.value, StringValue.class);
         this.obj = TypeConverterImpl.this.converterFactory.getDateTimeConverter().fromValue(v);
      }

      public void visit(UriType type) {
         StringValue v = (StringValue)ConvertUtil.narrowType(this.value, StringValue.class);
         this.obj = TypeConverterImpl.this.converterFactory.getUriConverter().fromValue(v);
      }

      public void visit(IdType idType) {
         StringValue v = (StringValue)ConvertUtil.narrowType(this.value, StringValue.class);
         this.obj = TypeConverterImpl.this.converterFactory.getIdConverter().fromValue(v);
      }

      public void visit(OptionalType type) {
         OptionalValue v = null;
         if (this.value != null) {
            boolean addOptional = TypeConverterImpl.this.permissive && this.value.getType() != DataType.OPTIONAL;
            v = addOptional ? new OptionalValue(this.value) : (OptionalValue)ConvertUtil.narrowType(this.value, OptionalValue.class);
         }

         this.obj = TypeConverterImpl.this.converterFactory.getOptionalConverter().fromValue(v, type, this.typeConverter);
      }

      public void visit(ListType type) {
         ListValue v = this.convertListValue();
         this.obj = TypeConverterImpl.this.converterFactory.getListConverter().fromValue(v, type, this.typeConverter);
      }

      public void visit(SetType type) {
         ListValue v = this.convertListValue();
         this.obj = TypeConverterImpl.this.converterFactory.getSetConverter().fromValue(v, type, this.typeConverter);
      }

      public void visit(MapType type) {
         Object v;
         if (this.value.getType() == DataType.STRUCTURE) {
            v = this.value;
         } else {
            v = this.convertListValue();
         }

         this.obj = TypeConverterImpl.this.converterFactory.getMapConverter().fromValue((DataValue)v, type, this.typeConverter);
      }

      public void visit(StructType type) {
         StructValue structValue = this.convertDynamically(true) ? new StructValue(type.getName()) : (StructValue)ConvertUtil.narrowType(this.value, StructValue.class);
         type.validate(structValue);
         this.obj = TypeConverterImpl.this.converterFactory.getStructConverter().fromValue(structValue, type, this.typeConverter);
      }

      private ListValue convertListValue() {
         return this.convertDynamically(true) ? new ListValue() : (ListValue)ConvertUtil.narrowType(this.value, ListValue.class);
      }

      public void visit(OpaqueType type) {
         this.obj = TypeConverterImpl.this.converterFactory.getOpaqueConverter().fromValue(this.value);
      }

      public void visit(TypeReference<? extends Type> type) {
         Type referredType = type.resolve();
         referredType.accept(this);
      }

      public void visit(EnumType type) {
         StringValue v = (StringValue)ConvertUtil.narrowType(this.value, StringValue.class);
         this.obj = TypeConverterImpl.this.converterFactory.getEnumConverter().fromValue(v, type, this.typeConverter);
      }

      public void visit(ErrorType type) {
         DataValue valueToConvert = this.value;
         ErrorValue ev;
         if (this.convertDynamically(true)) {
            valueToConvert = new ErrorValue(type.getName());
         } else if (TypeConverterImpl.this.permissive && !ErrorValue.class.isInstance(valueToConvert) && StructValue.class.isInstance(valueToConvert)) {
            ev = new ErrorValue(type.getName());
            StructValue sv = (StructValue)valueToConvert;
            Iterator i$ = sv.getFieldNames().iterator();

            while(i$.hasNext()) {
               String name = (String)i$.next();
               ev.setField(name, sv.getField(name));
            }

            valueToConvert = ev;
         }

         ev = (ErrorValue)ConvertUtil.narrowType(valueToConvert, ErrorValue.class);
         type.validate(ev);
         this.obj = TypeConverterImpl.this.converterFactory.getErrorConverter().fromValue(ev, type, this.typeConverter);
      }

      public void visit(DynamicStructType type) {
         StructValue structValue = (StructValue)ConvertUtil.narrowType(this.value, StructValue.class);
         type.validate(structValue, TypeConverterImpl.this.reusableThis());
         this.obj = TypeConverterImpl.this.converterFactory.getDynamicStructureConverter().fromValue(structValue, type, this.typeConverter);
      }

      public void visit(AnyErrorType type) {
         ErrorValue errorValue = (ErrorValue)ConvertUtil.narrowType(this.value, ErrorValue.class);
         this.obj = TypeConverterImpl.this.converterFactory.getAnyErrorConverter().fromValue(errorValue, type, this.typeConverter);
      }

      private boolean convertDynamically(boolean emptyValueAllowed) {
         if (TypeConverterImpl.this.permissive && this.value.getType() == DataType.STRING) {
            StringValue stringValue = (StringValue)ConvertUtil.narrowType(this.value, StringValue.class);
            if (emptyValueAllowed) {
               return stringValue.getValue().isEmpty();
            } else {
               return !stringValue.getValue().isEmpty();
            }
         } else {
            return false;
         }
      }

      private String getAsString(DataValue value) {
         return ((StringValue)ConvertUtil.narrowType(value, StringValue.class)).getValue();
      }
   }
}

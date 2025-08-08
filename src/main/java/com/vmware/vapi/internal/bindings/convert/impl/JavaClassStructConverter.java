package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.convert.ConverterException;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.internal.bindings.TypeConverter;
import com.vmware.vapi.internal.bindings.convert.UniTypeConverter;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Set;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class JavaClassStructConverter<V extends StructValue, T extends StructType> implements UniTypeConverter<V, T> {
   private static final Logger logger = LoggerFactory.getLogger(JavaClassStructConverter.class);
   private final Class<V> valueClass;
   private final Class<? extends Structure> typeClass;
   private final boolean skipUnsetOptionalFields;

   public JavaClassStructConverter(Class<V> valueClass, Class<? extends Structure> typeClass, boolean skipUnsetOptionalFields) {
      Validate.notNull(valueClass);
      Validate.notNull(typeClass);
      this.valueClass = valueClass;
      this.typeClass = typeClass;
      this.skipUnsetOptionalFields = skipUnsetOptionalFields;
   }

   public JavaClassStructConverter(Class<V> valueClass, Class<? extends Structure> typeClass) {
      this(valueClass, typeClass, false);
   }

   public Object fromValue(V value, T declaredType, TypeConverter typeConverter) {
      StaticStructure struct = this.createStructBinding(declaredType, value);
      Iterator i$ = declaredType.getFieldNames().iterator();

      while(i$.hasNext()) {
         String fieldName = (String)i$.next();
         Type fieldType = declaredType.getField(fieldName);
         DataValue fieldValue = null;
         if (value.hasField(fieldName)) {
            fieldValue = value.getField(fieldName);
         }

         try {
            Object fieldObj = typeConverter.convertToJava(fieldValue, fieldType);
            BindingsUtil.setStructureFieldValue(struct, declaredType, fieldName, fieldObj);
         } catch (RuntimeException var10) {
            throw new ConverterException(MessageFactory.getMessage("vapi.bindings.typeconverter.fromvalue.struct.field.error", fieldName, declaredType.getName()), var10);
         }
      }

      return struct;
   }

   public DataValue toValue(Object binding, T declaredType, TypeConverter typeConverter) {
      StaticStructure struct = (StaticStructure)ConvertUtil.narrowType(binding, StaticStructure.class);
      this.checkStructBinding(declaredType, struct);
      StructValue result = this.createStructInstance(declaredType.getName());
      Iterator i$ = declaredType.getFieldNames().iterator();

      while(true) {
         String fieldName;
         Object fieldBinding;
         Type fieldType;
         do {
            if (!i$.hasNext()) {
               if ("static".equals(System.getProperty("com.vmware.vapi.bindings.SerializationPolicy"))) {
                  return result;
               }

               i$ = struct._getDynamicFieldNames().iterator();

               while(i$.hasNext()) {
                  fieldName = (String)i$.next();
                  DataValue dataValue = struct._getDynamicField(fieldName);
                  result.setField(fieldName, dataValue);
               }

               return result;
            }

            fieldName = (String)i$.next();
            fieldBinding = BindingsUtil.getStructureFieldValue(struct, declaredType, fieldName);
            fieldType = declaredType.getField(fieldName);
            if (fieldBinding != null) {
               break;
            }

            if (!(fieldType instanceof OptionalType)) {
               throw new ConverterException(MessageFactory.getMessage("vapi.bindings.typeconverter.tovalue.struct.field.missing", fieldName, declaredType.getName()));
            }
         } while(this.skipUnsetOptionalFields);

         try {
            DataValue dataValue = typeConverter.convertToVapi(fieldBinding, fieldType);
            result.setField(fieldName, dataValue);
         } catch (RuntimeException var11) {
            throw new ConverterException(MessageFactory.getMessage("vapi.bindings.typeconverter.tovalue.struct.field.error", fieldName, declaredType.getName()), var11);
         }
      }
   }

   private StructValue extractDynamicFields(StructType structType, StructValue value) {
      StructValue dynamicFieldsStructValue = this.createStructInstance(value.getName());
      Set<String> staticFields = structType.getFieldNames();
      Iterator i$ = value.getFieldNames().iterator();

      while(i$.hasNext()) {
         String fieldName = (String)i$.next();
         if (!staticFields.contains(fieldName)) {
            dynamicFieldsStructValue.setField(fieldName, value.getField(fieldName));
         }
      }

      return dynamicFieldsStructValue;
   }

   private StaticStructure createStructBinding(StructType structType, StructValue value) {
      Class structClass = this.getStructClass(structType);

      try {
         Method ctor = structClass.getMethod("_newInstance", StructValue.class);
         return (StaticStructure)ctor.invoke((Object)null, this.extractDynamicFields(structType, value));
      } catch (Exception var6) {
         Message message = MessageFactory.getMessage("vapi.bindings.structbinding.struct.ctor.error", structType.getName(), structClass.getCanonicalName());
         logger.error(message.toString());
         throw new ConverterException(message, var6);
      }
   }

   private void checkStructBinding(StructType structType, Structure struct) {
      Class<? extends Structure> expectedClass = this.getStructClass(structType);
      if (!expectedClass.isInstance(struct)) {
         throw new ConverterException("vapi.bindings.structbinding.unexpected.binding.class", new String[]{expectedClass.getCanonicalName(), structType.getName(), struct.getClass().getCanonicalName()});
      }
   }

   private Class<? extends Structure> getStructClass(StructType structType) {
      if (!this.typeClass.isAssignableFrom(structType.getBindingClass())) {
         Message message = MessageFactory.getMessage("vapi.bindings.structbinding.inconsistent.type.info", structType.getBindingClass().getCanonicalName());
         logger.error(message.toString());
         throw new ConverterException(message);
      } else {
         Class<? extends Structure> structClass = (Class<? extends Structure>) structType.getBindingClass();
         return structClass;
      }
   }

   private V createStructInstance(String name) {
      try {
         return this.valueClass.getConstructor(String.class).newInstance(name);
      } catch (Exception var3) {
         throw new IllegalArgumentException(var3);
      }
   }
}

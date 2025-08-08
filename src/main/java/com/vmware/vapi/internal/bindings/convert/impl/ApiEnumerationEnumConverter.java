package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.convert.ConverterException;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StringValue;
import com.vmware.vapi.internal.bindings.TypeConverter;
import com.vmware.vapi.internal.bindings.convert.UniTypeConverter;
import java.lang.reflect.Method;

public class ApiEnumerationEnumConverter implements UniTypeConverter<StringValue, EnumType> {
   public Object fromValue(StringValue value, EnumType declaredType, TypeConverter typeConverter) {
      Class enumClass = this.verifyBindingClass(declaredType.getBindingClass());

      try {
         Method valueOf = enumClass.getDeclaredMethod("valueOf", String.class);
         Object obj = valueOf.invoke((Object)null, value.getValue());
         return enumClass.cast(obj);
      } catch (Exception var7) {
         throw new ConverterException(MessageFactory.getMessage("vapi.bindings.typeconverter.enum.valueof.error", enumClass.getCanonicalName(), value.getValue()), var7);
      }
   }

   public DataValue toValue(Object binding, EnumType declaredType, TypeConverter typeConverter) {
      Class<? extends ApiEnumeration<?>> enumClass = this.verifyBindingClass(declaredType.getBindingClass());
      ApiEnumeration<?> e = (ApiEnumeration)ConvertUtil.narrowType(binding, enumClass);
      return typeConverter.convertToVapi(e.name(), new StringType());
   }

   private Class<? extends ApiEnumeration<?>> verifyBindingClass(Class<?> c) {
      if (ApiEnumeration.class.isAssignableFrom(c)) {
          Class<? extends ApiEnumeration<?>> result = (Class<? extends ApiEnumeration<?>>) c;
         return result;
      } else {
         throw new ConverterException(MessageFactory.getMessage("vapi.bindings.typeconverter.enum.invalid.binding.class", c.getCanonicalName()));
      }
   }
}

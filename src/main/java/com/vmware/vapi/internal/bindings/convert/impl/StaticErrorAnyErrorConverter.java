package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.UnresolvedError;
import com.vmware.vapi.bindings.type.AnyErrorType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.internal.bindings.TypeConverter;
import com.vmware.vapi.internal.bindings.convert.NameToTypeResolver;
import com.vmware.vapi.internal.bindings.convert.UniTypeConverter;
import org.apache.commons.lang.Validate;

public final class StaticErrorAnyErrorConverter implements UniTypeConverter<ErrorValue, AnyErrorType> {
   private final NameToTypeResolver resolver;

   public StaticErrorAnyErrorConverter(NameToTypeResolver resolver) {
      Validate.notNull(resolver);
      this.resolver = resolver;
   }

   public Object fromValue(ErrorValue value, AnyErrorType declaredType, TypeConverter typeConverter) {
      Type type = this.resolver.resolve(value.getName());
      return type != null ? typeConverter.convertToJava(value, type) : new UnresolvedError(value);
   }

   public DataValue toValue(Object binding, AnyErrorType declaredType, TypeConverter typeConverter) {
      if (binding instanceof StaticStructure) {
         StaticStructure struct = (StaticStructure)binding;
         Type type = struct._getType();
         return typeConverter.convertToVapi(binding, type);
      } else {
         UnresolvedError error = (UnresolvedError)ConvertUtil.narrowType(binding, UnresolvedError.class);
         return error._getDataValue();
      }
   }
}

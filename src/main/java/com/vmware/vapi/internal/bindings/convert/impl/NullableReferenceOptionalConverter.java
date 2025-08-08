package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.OptionalValue;
import com.vmware.vapi.internal.bindings.TypeConverter;
import com.vmware.vapi.internal.bindings.convert.UniTypeConverter;

public final class NullableReferenceOptionalConverter implements UniTypeConverter<OptionalValue, OptionalType> {
   public Object fromValue(OptionalValue value, OptionalType declaredType, TypeConverter typeConverter) {
      Object element = null;
      Type elementType;
      if (value != null && value.isSet()) {
         elementType = declaredType.getElementType();
         DataValue elementVal = value.getValue();
         element = typeConverter.convertToJava(elementVal, elementType);
      } else if (declaredType.getElementType() instanceof OptionalType) {
         elementType = declaredType.getElementType();
         element = typeConverter.convertToJava(value, elementType);
      }

      return element;
   }

   public DataValue toValue(Object binding, OptionalType declaredType, TypeConverter typeConverter) {
      if (binding == null && !(declaredType.getElementType() instanceof OptionalType)) {
         return OptionalValue.UNSET;
      } else {
         DataValue e = typeConverter.convertToVapi(binding, declaredType.getElementType());
         return new OptionalValue(e);
      }
   }
}

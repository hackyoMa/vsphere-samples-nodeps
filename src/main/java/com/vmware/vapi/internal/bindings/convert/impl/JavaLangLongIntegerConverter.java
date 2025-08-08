package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.data.IntegerValue;
import com.vmware.vapi.internal.bindings.convert.PrimitiveConverter;

public final class JavaLangLongIntegerConverter implements PrimitiveConverter<IntegerValue> {
   public Long fromValue(IntegerValue value) {
      return value.getValue();
   }

   public IntegerValue toValue(Object primitiveBinding) {
      Long bind = (Long)ConvertUtil.narrowType(primitiveBinding, Long.class);
      return new IntegerValue(bind);
   }
}

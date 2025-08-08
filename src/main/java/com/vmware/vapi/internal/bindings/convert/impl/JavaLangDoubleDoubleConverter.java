package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.data.DoubleValue;
import com.vmware.vapi.internal.bindings.convert.PrimitiveConverter;

public final class JavaLangDoubleDoubleConverter implements PrimitiveConverter<DoubleValue> {
   public Double fromValue(DoubleValue value) {
      return value.getValue();
   }

   public DoubleValue toValue(Object primitiveBinding) {
      Double bind = (Double)ConvertUtil.narrowType(primitiveBinding, Double.class);
      return new DoubleValue(bind);
   }
}

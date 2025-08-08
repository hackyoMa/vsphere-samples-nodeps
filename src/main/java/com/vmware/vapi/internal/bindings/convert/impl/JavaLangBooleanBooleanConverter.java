package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.data.BooleanValue;
import com.vmware.vapi.internal.bindings.convert.PrimitiveConverter;

public final class JavaLangBooleanBooleanConverter implements PrimitiveConverter<BooleanValue> {
   public Boolean fromValue(BooleanValue value) {
      return value.getValue();
   }

   public BooleanValue toValue(Object primitiveBinding) {
      Boolean bind = (Boolean)ConvertUtil.narrowType(primitiveBinding, Boolean.class);
      return BooleanValue.getInstance(bind);
   }
}

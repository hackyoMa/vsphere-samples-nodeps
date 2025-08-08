package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.data.StringValue;
import com.vmware.vapi.internal.bindings.convert.PrimitiveConverter;

public final class JavaLangStringStringConverter implements PrimitiveConverter<StringValue> {
   public String fromValue(StringValue value) {
      return value.getValue();
   }

   public StringValue toValue(Object primitiveBinding) {
      String bind = (String)ConvertUtil.narrowType(primitiveBinding, String.class);
      return new StringValue(bind);
   }
}

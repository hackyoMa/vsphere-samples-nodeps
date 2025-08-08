package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.data.SecretValue;
import com.vmware.vapi.internal.bindings.convert.PrimitiveConverter;

public class CharArraySecretConverter implements PrimitiveConverter<SecretValue> {
   public char[] fromValue(SecretValue value) {
      return value.getValue();
   }

   public SecretValue toValue(Object primitiveBinding) {
      char[] bind = (char[])ConvertUtil.narrowType(primitiveBinding, char[].class);
      return new SecretValue(bind);
   }
}

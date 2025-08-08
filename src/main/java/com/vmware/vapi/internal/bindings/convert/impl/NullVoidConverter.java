package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.bindings.convert.ConverterException;
import com.vmware.vapi.data.VoidValue;
import com.vmware.vapi.internal.bindings.convert.PrimitiveConverter;

public final class NullVoidConverter implements PrimitiveConverter<VoidValue> {
   public Object fromValue(VoidValue value) {
      return null;
   }

   public VoidValue toValue(Object primitiveBinding) {
      if (primitiveBinding != null) {
         throw new ConverterException("vapi.bindings.typeconverter.voiddef.expect.null", new String[]{primitiveBinding.getClass().getCanonicalName()});
      } else {
         return VoidValue.getInstance();
      }
   }
}

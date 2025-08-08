package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.data.BlobValue;
import com.vmware.vapi.internal.bindings.convert.PrimitiveConverter;

public final class ByteArrayBinaryConverter implements PrimitiveConverter<BlobValue> {
   public byte[] fromValue(BlobValue value) {
      return value.getValue();
   }

   public BlobValue toValue(Object primitiveBinding) {
      byte[] bind = (byte[])ConvertUtil.narrowType(primitiveBinding, byte[].class);
      return new BlobValue(bind);
   }
}

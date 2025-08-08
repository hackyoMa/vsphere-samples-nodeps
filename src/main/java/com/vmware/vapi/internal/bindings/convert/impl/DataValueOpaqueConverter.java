package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.internal.bindings.convert.PrimitiveConverter;

public final class DataValueOpaqueConverter implements PrimitiveConverter<DataValue> {
   public DataValue fromValue(DataValue value) {
      return value;
   }

   public DataValue toValue(Object primitiveBinding) {
      return (DataValue)ConvertUtil.narrowType(primitiveBinding, DataValue.class);
   }
}

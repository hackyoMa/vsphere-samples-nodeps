package com.vmware.vapi.internal.bindings.convert;

import com.vmware.vapi.data.DataValue;

public interface PrimitiveConverter<T extends DataValue> {
   Object fromValue(T var1);

   T toValue(Object var1);
}

package com.vmware.vapi.internal.bindings.convert;

import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.internal.bindings.TypeConverter;

public interface UniTypeConverter<V extends DataValue, T extends Type> {
   Object fromValue(V var1, T var2, TypeConverter var3);

   DataValue toValue(Object var1, T var2, TypeConverter var3);
}

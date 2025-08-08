package com.vmware.vapi.internal.bindings;

import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.DataValue;

public interface TypeConverter {
   <T> T convertToJava(DataValue var1, Type var2);

   DataValue convertToVapi(Object var1, Type var2);

   TypeConverter reusableThis();
}

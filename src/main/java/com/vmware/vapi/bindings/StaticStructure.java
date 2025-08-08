package com.vmware.vapi.bindings;

import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.data.DataValue;
import java.util.Set;

public interface StaticStructure extends Structure {
   StructType _getType();

   void _validate();

   String toString();

   void _setDynamicField(String var1, DataValue var2);

   DataValue _getDynamicField(String var1);

   Set<String> _getDynamicFieldNames();
}

package com.vmware.vapi.bindings;

import com.vmware.vapi.data.StructValue;

public interface Structure {
   StructValue _getDataValue();

   boolean _hasTypeNameOf(Class<? extends Structure> var1);

   <T extends Structure> T _convertTo(Class<T> var1);

   String _getCanonicalName();
}

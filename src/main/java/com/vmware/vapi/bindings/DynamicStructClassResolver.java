package com.vmware.vapi.bindings;

import com.vmware.vapi.data.StructValue;

public interface DynamicStructClassResolver {
   Class<? extends StaticStructure> resolveTargetClass(StructValue var1);
}

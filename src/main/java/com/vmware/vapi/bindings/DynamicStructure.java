package com.vmware.vapi.bindings;

public interface DynamicStructure extends Structure {
   <T> T getField(String var1, Class<T> var2);

   <T> void setField(String var1, T var2, Class<T> var3);
}

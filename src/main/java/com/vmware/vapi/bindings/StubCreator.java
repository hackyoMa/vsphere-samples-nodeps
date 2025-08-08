package com.vmware.vapi.bindings;

public interface StubCreator {
   <T extends Service> T createStub(Class<T> var1);

   <T extends Service> T createStub(Class<T> var1, StubConfigurationBase var2);
}

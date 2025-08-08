package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.server.AsyncContext;

public interface ProviderProvider extends com.vmware.vapi.bindings.Service, ProviderTypes {
   void get(AsyncContext<ProviderTypes.Info> var1);
}

package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.server.InvocationContext;

public interface ProviderSyncProvider extends com.vmware.vapi.bindings.Service, ProviderTypes {
   ProviderTypes.Info get(InvocationContext var1);
}

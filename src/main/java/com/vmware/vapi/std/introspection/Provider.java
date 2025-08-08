package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Provider extends com.vmware.vapi.bindings.Service, ProviderTypes {
   ProviderTypes.Info get();

   ProviderTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<ProviderTypes.Info> var1);

   void get(AsyncCallback<ProviderTypes.Info> var1, InvocationConfig var2);
}

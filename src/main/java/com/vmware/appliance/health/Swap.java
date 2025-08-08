package com.vmware.appliance.health;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Swap extends Service, SwapTypes {
   SwapTypes.HealthLevel get();

   SwapTypes.HealthLevel get(InvocationConfig var1);

   void get(AsyncCallback<SwapTypes.HealthLevel> var1);

   void get(AsyncCallback<SwapTypes.HealthLevel> var1, InvocationConfig var2);
}

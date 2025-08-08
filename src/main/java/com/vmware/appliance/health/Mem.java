package com.vmware.appliance.health;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Mem extends Service, MemTypes {
   MemTypes.HealthLevel get();

   MemTypes.HealthLevel get(InvocationConfig var1);

   void get(AsyncCallback<MemTypes.HealthLevel> var1);

   void get(AsyncCallback<MemTypes.HealthLevel> var1, InvocationConfig var2);
}

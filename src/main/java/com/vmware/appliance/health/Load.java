package com.vmware.appliance.health;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Load extends Service, LoadTypes {
   LoadTypes.HealthLevel get();

   LoadTypes.HealthLevel get(InvocationConfig var1);

   void get(AsyncCallback<LoadTypes.HealthLevel> var1);

   void get(AsyncCallback<LoadTypes.HealthLevel> var1, InvocationConfig var2);
}

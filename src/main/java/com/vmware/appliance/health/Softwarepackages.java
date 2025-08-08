package com.vmware.appliance.health;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Softwarepackages extends Service, SoftwarepackagesTypes {
   SoftwarepackagesTypes.HealthLevel get();

   SoftwarepackagesTypes.HealthLevel get(InvocationConfig var1);

   void get(AsyncCallback<SoftwarepackagesTypes.HealthLevel> var1);

   void get(AsyncCallback<SoftwarepackagesTypes.HealthLevel> var1, InvocationConfig var2);
}

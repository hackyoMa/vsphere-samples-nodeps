package com.vmware.appliance.health;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Storage extends Service, StorageTypes {
   StorageTypes.HealthLevel get();

   StorageTypes.HealthLevel get(InvocationConfig var1);

   void get(AsyncCallback<StorageTypes.HealthLevel> var1);

   void get(AsyncCallback<StorageTypes.HealthLevel> var1, InvocationConfig var2);
}

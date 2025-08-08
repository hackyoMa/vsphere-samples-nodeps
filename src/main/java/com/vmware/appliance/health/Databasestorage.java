package com.vmware.appliance.health;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Databasestorage extends Service, DatabasestorageTypes {
   DatabasestorageTypes.HealthLevel get();

   DatabasestorageTypes.HealthLevel get(InvocationConfig var1);

   void get(AsyncCallback<DatabasestorageTypes.HealthLevel> var1);

   void get(AsyncCallback<DatabasestorageTypes.HealthLevel> var1, InvocationConfig var2);
}

package com.vmware.vmc.orgs.account_link;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.MapZonesRequest;
import com.vmware.vmc.model.Task;

public interface MapCustomerZones extends Service, MapCustomerZonesTypes {
   Task post(String var1, MapZonesRequest var2);

   Task post(String var1, MapZonesRequest var2, InvocationConfig var3);

   void post(String var1, MapZonesRequest var2, AsyncCallback<Task> var3);

   void post(String var1, MapZonesRequest var2, AsyncCallback<Task> var3, InvocationConfig var4);
}

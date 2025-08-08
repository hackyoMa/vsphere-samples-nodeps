package com.vmware.appliance;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Networking extends Service, NetworkingTypes {
   NetworkingTypes.Info get();

   NetworkingTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<NetworkingTypes.Info> var1);

   void get(AsyncCallback<NetworkingTypes.Info> var1, InvocationConfig var2);

   void update(NetworkingTypes.UpdateSpec var1);

   void update(NetworkingTypes.UpdateSpec var1, InvocationConfig var2);

   void update(NetworkingTypes.UpdateSpec var1, AsyncCallback<Void> var2);

   void update(NetworkingTypes.UpdateSpec var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void reset();

   void reset(InvocationConfig var1);

   void reset(AsyncCallback<Void> var1);

   void reset(AsyncCallback<Void> var1, InvocationConfig var2);
}

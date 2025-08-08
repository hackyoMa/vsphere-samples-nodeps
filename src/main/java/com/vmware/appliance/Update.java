package com.vmware.appliance;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Update extends Service, UpdateTypes {
   UpdateTypes.Info get();

   UpdateTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<UpdateTypes.Info> var1);

   void get(AsyncCallback<UpdateTypes.Info> var1, InvocationConfig var2);

   void cancel();

   void cancel(InvocationConfig var1);

   void cancel(AsyncCallback<Void> var1);

   void cancel(AsyncCallback<Void> var1, InvocationConfig var2);
}

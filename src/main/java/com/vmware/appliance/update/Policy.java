package com.vmware.appliance.update;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Policy extends Service, PolicyTypes {
   PolicyTypes.Info get();

   PolicyTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<PolicyTypes.Info> var1);

   void get(AsyncCallback<PolicyTypes.Info> var1, InvocationConfig var2);

   void set(PolicyTypes.Config var1);

   void set(PolicyTypes.Config var1, InvocationConfig var2);

   void set(PolicyTypes.Config var1, AsyncCallback<Void> var2);

   void set(PolicyTypes.Config var1, AsyncCallback<Void> var2, InvocationConfig var3);
}

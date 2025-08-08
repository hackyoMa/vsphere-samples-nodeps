package com.vmware.vcenter.vm.storage;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Policy extends Service, PolicyTypes {
   void update(String var1, PolicyTypes.UpdateSpec var2);

   void update(String var1, PolicyTypes.UpdateSpec var2, InvocationConfig var3);

   void update(String var1, PolicyTypes.UpdateSpec var2, AsyncCallback<Void> var3);

   void update(String var1, PolicyTypes.UpdateSpec var2, AsyncCallback<Void> var3, InvocationConfig var4);

   PolicyTypes.Info get(String var1);

   PolicyTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<PolicyTypes.Info> var2);

   void get(String var1, AsyncCallback<PolicyTypes.Info> var2, InvocationConfig var3);
}

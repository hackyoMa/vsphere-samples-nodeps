package com.vmware.vcenter.vm.guest;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Identity extends Service, IdentityTypes {
   IdentityTypes.Info get(String var1);

   IdentityTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<IdentityTypes.Info> var2);

   void get(String var1, AsyncCallback<IdentityTypes.Info> var2, InvocationConfig var3);
}

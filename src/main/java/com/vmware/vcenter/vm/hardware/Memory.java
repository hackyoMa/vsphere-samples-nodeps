package com.vmware.vcenter.vm.hardware;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Memory extends Service, MemoryTypes {
   MemoryTypes.Info get(String var1);

   MemoryTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<MemoryTypes.Info> var2);

   void get(String var1, AsyncCallback<MemoryTypes.Info> var2, InvocationConfig var3);

   void update(String var1, MemoryTypes.UpdateSpec var2);

   void update(String var1, MemoryTypes.UpdateSpec var2, InvocationConfig var3);

   void update(String var1, MemoryTypes.UpdateSpec var2, AsyncCallback<Void> var3);

   void update(String var1, MemoryTypes.UpdateSpec var2, AsyncCallback<Void> var3, InvocationConfig var4);
}

package com.vmware.vcenter.vm;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Hardware extends Service, HardwareTypes {
   HardwareTypes.Info get(String var1);

   HardwareTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<HardwareTypes.Info> var2);

   void get(String var1, AsyncCallback<HardwareTypes.Info> var2, InvocationConfig var3);

   void update(String var1, HardwareTypes.UpdateSpec var2);

   void update(String var1, HardwareTypes.UpdateSpec var2, InvocationConfig var3);

   void update(String var1, HardwareTypes.UpdateSpec var2, AsyncCallback<Void> var3);

   void update(String var1, HardwareTypes.UpdateSpec var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void upgrade(String var1, HardwareTypes.Version var2);

   void upgrade(String var1, HardwareTypes.Version var2, InvocationConfig var3);

   void upgrade(String var1, HardwareTypes.Version var2, AsyncCallback<Void> var3);

   void upgrade(String var1, HardwareTypes.Version var2, AsyncCallback<Void> var3, InvocationConfig var4);
}

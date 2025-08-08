package com.vmware.vcenter.vm.guest;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Power extends Service, PowerTypes {
   PowerTypes.Info get(String var1);

   PowerTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<PowerTypes.Info> var2);

   void get(String var1, AsyncCallback<PowerTypes.Info> var2, InvocationConfig var3);

   void shutdown(String var1);

   void shutdown(String var1, InvocationConfig var2);

   void shutdown(String var1, AsyncCallback<Void> var2);

   void shutdown(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void reboot(String var1);

   void reboot(String var1, InvocationConfig var2);

   void reboot(String var1, AsyncCallback<Void> var2);

   void reboot(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void standby(String var1);

   void standby(String var1, InvocationConfig var2);

   void standby(String var1, AsyncCallback<Void> var2);

   void standby(String var1, AsyncCallback<Void> var2, InvocationConfig var3);
}

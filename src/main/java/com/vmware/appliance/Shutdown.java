package com.vmware.appliance;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Shutdown extends Service, ShutdownTypes {
   void cancel();

   void cancel(InvocationConfig var1);

   void cancel(AsyncCallback<Void> var1);

   void cancel(AsyncCallback<Void> var1, InvocationConfig var2);

   void poweroff(long var1, String var3);

   void poweroff(long var1, String var3, InvocationConfig var4);

   void poweroff(long var1, String var3, AsyncCallback<Void> var4);

   void poweroff(long var1, String var3, AsyncCallback<Void> var4, InvocationConfig var5);

   void reboot(long var1, String var3);

   void reboot(long var1, String var3, InvocationConfig var4);

   void reboot(long var1, String var3, AsyncCallback<Void> var4);

   void reboot(long var1, String var3, AsyncCallback<Void> var4, InvocationConfig var5);

   ShutdownTypes.ShutdownConfig get();

   ShutdownTypes.ShutdownConfig get(InvocationConfig var1);

   void get(AsyncCallback<ShutdownTypes.ShutdownConfig> var1);

   void get(AsyncCallback<ShutdownTypes.ShutdownConfig> var1, InvocationConfig var2);
}

package com.vmware.vcenter.vm;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Power extends Service, PowerTypes {
   PowerTypes.Info get(String var1);

   PowerTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<PowerTypes.Info> var2);

   void get(String var1, AsyncCallback<PowerTypes.Info> var2, InvocationConfig var3);

   void start(String var1);

   void start(String var1, InvocationConfig var2);

   void start(String var1, AsyncCallback<Void> var2);

   void start(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void stop(String var1);

   void stop(String var1, InvocationConfig var2);

   void stop(String var1, AsyncCallback<Void> var2);

   void stop(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void suspend(String var1);

   void suspend(String var1, InvocationConfig var2);

   void suspend(String var1, AsyncCallback<Void> var2);

   void suspend(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void reset(String var1);

   void reset(String var1, InvocationConfig var2);

   void reset(String var1, AsyncCallback<Void> var2);

   void reset(String var1, AsyncCallback<Void> var2, InvocationConfig var3);
}

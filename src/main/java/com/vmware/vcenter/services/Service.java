package com.vmware.vcenter.services;

import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Map;

public interface Service extends com.vmware.vapi.bindings.Service, ServiceTypes {
   void start(String var1);

   void start(String var1, InvocationConfig var2);

   void start(String var1, AsyncCallback<Void> var2);

   void start(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void stop(String var1);

   void stop(String var1, InvocationConfig var2);

   void stop(String var1, AsyncCallback<Void> var2);

   void stop(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void restart(String var1);

   void restart(String var1, InvocationConfig var2);

   void restart(String var1, AsyncCallback<Void> var2);

   void restart(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   ServiceTypes.Info get(String var1);

   ServiceTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<ServiceTypes.Info> var2);

   void get(String var1, AsyncCallback<ServiceTypes.Info> var2, InvocationConfig var3);

   void update(String var1, ServiceTypes.UpdateSpec var2);

   void update(String var1, ServiceTypes.UpdateSpec var2, InvocationConfig var3);

   void update(String var1, ServiceTypes.UpdateSpec var2, AsyncCallback<Void> var3);

   void update(String var1, ServiceTypes.UpdateSpec var2, AsyncCallback<Void> var3, InvocationConfig var4);

   Map<String, ServiceTypes.Info> listDetails();

   Map<String, ServiceTypes.Info> listDetails(InvocationConfig var1);

   void listDetails(AsyncCallback<Map<String, ServiceTypes.Info>> var1);

   void listDetails(AsyncCallback<Map<String, ServiceTypes.Info>> var1, InvocationConfig var2);
}

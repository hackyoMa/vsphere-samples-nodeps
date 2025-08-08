package com.vmware.appliance;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Map;

public interface Services extends Service, ServicesTypes {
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

   ServicesTypes.Info get(String var1);

   ServicesTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<ServicesTypes.Info> var2);

   void get(String var1, AsyncCallback<ServicesTypes.Info> var2, InvocationConfig var3);

   Map<String, ServicesTypes.Info> list();

   Map<String, ServicesTypes.Info> list(InvocationConfig var1);

   void list(AsyncCallback<Map<String, ServicesTypes.Info>> var1);

   void list(AsyncCallback<Map<String, ServicesTypes.Info>> var1, InvocationConfig var2);
}

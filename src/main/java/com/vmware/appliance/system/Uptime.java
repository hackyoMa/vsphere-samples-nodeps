package com.vmware.appliance.system;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Uptime extends Service, UptimeTypes {
   double get();

   double get(InvocationConfig var1);

   void get(AsyncCallback<Double> var1);

   void get(AsyncCallback<Double> var1, InvocationConfig var2);
}

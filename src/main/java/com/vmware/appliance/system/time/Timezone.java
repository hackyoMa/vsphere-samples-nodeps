package com.vmware.appliance.system.time;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Timezone extends Service, TimezoneTypes {
   void set(String var1);

   void set(String var1, InvocationConfig var2);

   void set(String var1, AsyncCallback<Void> var2);

   void set(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   String get();

   String get(InvocationConfig var1);

   void get(AsyncCallback<String> var1);

   void get(AsyncCallback<String> var1, InvocationConfig var2);
}

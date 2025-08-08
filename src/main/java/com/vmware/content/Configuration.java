package com.vmware.content;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Configuration extends Service, ConfigurationTypes {
   void update(ConfigurationModel var1);

   void update(ConfigurationModel var1, InvocationConfig var2);

   void update(ConfigurationModel var1, AsyncCallback<Void> var2);

   void update(ConfigurationModel var1, AsyncCallback<Void> var2, InvocationConfig var3);

   ConfigurationModel get();

   ConfigurationModel get(InvocationConfig var1);

   void get(AsyncCallback<ConfigurationModel> var1);

   void get(AsyncCallback<ConfigurationModel> var1, InvocationConfig var2);
}

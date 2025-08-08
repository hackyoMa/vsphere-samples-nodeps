package com.vmware.appliance.access;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Consolecli extends Service, ConsolecliTypes {
   void set(boolean var1);

   void set(boolean var1, InvocationConfig var2);

   void set(boolean var1, AsyncCallback<Void> var2);

   void set(boolean var1, AsyncCallback<Void> var2, InvocationConfig var3);

   boolean get();

   boolean get(InvocationConfig var1);

   void get(AsyncCallback<Boolean> var1);

   void get(AsyncCallback<Boolean> var1, InvocationConfig var2);
}

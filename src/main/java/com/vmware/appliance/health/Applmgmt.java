package com.vmware.appliance.health;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Applmgmt extends Service, ApplmgmtTypes {
   String get();

   String get(InvocationConfig var1);

   void get(AsyncCallback<String> var1);

   void get(AsyncCallback<String> var1, InvocationConfig var2);
}

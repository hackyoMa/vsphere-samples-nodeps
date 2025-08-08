package com.vmware.vcenter.datastore;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface DefaultPolicy extends Service, DefaultPolicyTypes {
   String get(String var1);

   String get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<String> var2);

   void get(String var1, AsyncCallback<String> var2, InvocationConfig var3);
}

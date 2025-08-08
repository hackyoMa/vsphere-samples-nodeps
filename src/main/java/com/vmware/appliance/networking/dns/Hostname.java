package com.vmware.appliance.networking.dns;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Hostname extends Service, HostnameTypes {
   HostnameTypes.TestStatusInfo test(String var1);

   HostnameTypes.TestStatusInfo test(String var1, InvocationConfig var2);

   void test(String var1, AsyncCallback<HostnameTypes.TestStatusInfo> var2);

   void test(String var1, AsyncCallback<HostnameTypes.TestStatusInfo> var2, InvocationConfig var3);

   void set(String var1);

   void set(String var1, InvocationConfig var2);

   void set(String var1, AsyncCallback<Void> var2);

   void set(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   String get();

   String get(InvocationConfig var1);

   void get(AsyncCallback<String> var1);

   void get(AsyncCallback<String> var1, InvocationConfig var2);
}

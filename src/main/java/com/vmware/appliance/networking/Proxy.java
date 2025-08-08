package com.vmware.appliance.networking;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Map;

public interface Proxy extends Service, ProxyTypes {
   ProxyTypes.TestResult test(String var1, String var2, ProxyTypes.Config var3);

   ProxyTypes.TestResult test(String var1, String var2, ProxyTypes.Config var3, InvocationConfig var4);

   void test(String var1, String var2, ProxyTypes.Config var3, AsyncCallback<ProxyTypes.TestResult> var4);

   void test(String var1, String var2, ProxyTypes.Config var3, AsyncCallback<ProxyTypes.TestResult> var4, InvocationConfig var5);

   void set(String var1, ProxyTypes.Config var2);

   void set(String var1, ProxyTypes.Config var2, InvocationConfig var3);

   void set(String var1, ProxyTypes.Config var2, AsyncCallback<Void> var3);

   void set(String var1, ProxyTypes.Config var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void delete(String var1);

   void delete(String var1, InvocationConfig var2);

   void delete(String var1, AsyncCallback<Void> var2);

   void delete(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   Map<ProxyTypes.Protocol, ProxyTypes.Config> list();

   Map<ProxyTypes.Protocol, ProxyTypes.Config> list(InvocationConfig var1);

   void list(AsyncCallback<Map<ProxyTypes.Protocol, ProxyTypes.Config>> var1);

   void list(AsyncCallback<Map<ProxyTypes.Protocol, ProxyTypes.Config>> var1, InvocationConfig var2);

   ProxyTypes.Config get(String var1);

   ProxyTypes.Config get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<ProxyTypes.Config> var2);

   void get(String var1, AsyncCallback<ProxyTypes.Config> var2, InvocationConfig var3);
}

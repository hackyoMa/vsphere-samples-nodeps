package com.vmware.appliance.networking;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface NoProxy extends Service, NoProxyTypes {
   void set(List<String> var1);

   void set(List<String> var1, InvocationConfig var2);

   void set(List<String> var1, AsyncCallback<Void> var2);

   void set(List<String> var1, AsyncCallback<Void> var2, InvocationConfig var3);

   List<String> get();

   List<String> get(InvocationConfig var1);

   void get(AsyncCallback<List<String>> var1);

   void get(AsyncCallback<List<String>> var1, InvocationConfig var2);
}

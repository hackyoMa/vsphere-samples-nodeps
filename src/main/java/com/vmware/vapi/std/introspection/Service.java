package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Set;

public interface Service extends com.vmware.vapi.bindings.Service, ServiceTypes {
   Set<String> list();

   Set<String> list(InvocationConfig var1);

   void list(AsyncCallback<Set<String>> var1);

   void list(AsyncCallback<Set<String>> var1, InvocationConfig var2);

   ServiceTypes.Info get(String var1);

   ServiceTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<ServiceTypes.Info> var2);

   void get(String var1, AsyncCallback<ServiceTypes.Info> var2, InvocationConfig var3);
}

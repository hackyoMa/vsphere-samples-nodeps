package com.vmware.vapi.metadata.authentication;

import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Service extends com.vmware.vapi.bindings.Service, ServiceTypes {
   List<String> list();

   List<String> list(InvocationConfig var1);

   void list(AsyncCallback<List<String>> var1);

   void list(AsyncCallback<List<String>> var1, InvocationConfig var2);

   ServiceInfo get(String var1);

   ServiceInfo get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<ServiceInfo> var2);

   void get(String var1, AsyncCallback<ServiceInfo> var2, InvocationConfig var3);
}

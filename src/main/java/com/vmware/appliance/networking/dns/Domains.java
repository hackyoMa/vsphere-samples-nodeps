package com.vmware.appliance.networking.dns;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Domains extends Service, DomainsTypes {
   void add(String var1);

   void add(String var1, InvocationConfig var2);

   void add(String var1, AsyncCallback<Void> var2);

   void add(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void set(List<String> var1);

   void set(List<String> var1, InvocationConfig var2);

   void set(List<String> var1, AsyncCallback<Void> var2);

   void set(List<String> var1, AsyncCallback<Void> var2, InvocationConfig var3);

   List<String> list();

   List<String> list(InvocationConfig var1);

   void list(AsyncCallback<List<String>> var1);

   void list(AsyncCallback<List<String>> var1, InvocationConfig var2);
}

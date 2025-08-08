package com.vmware.vcenter.hvc.management;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Set;

public interface Administrators extends Service, AdministratorsTypes {
   void add(String var1);

   void add(String var1, InvocationConfig var2);

   void add(String var1, AsyncCallback<Void> var2);

   void add(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void remove(String var1);

   void remove(String var1, InvocationConfig var2);

   void remove(String var1, AsyncCallback<Void> var2);

   void remove(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   Set<String> get();

   Set<String> get(InvocationConfig var1);

   void get(AsyncCallback<Set<String>> var1);

   void get(AsyncCallback<Set<String>> var1, InvocationConfig var2);
}

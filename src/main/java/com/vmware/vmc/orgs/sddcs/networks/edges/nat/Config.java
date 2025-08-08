package com.vmware.vmc.orgs.sddcs.networks.edges.nat;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.Nat;

public interface Config extends Service, ConfigTypes {
   void delete(String var1, String var2, String var3);

   void delete(String var1, String var2, String var3, InvocationConfig var4);

   void delete(String var1, String var2, String var3, AsyncCallback<Void> var4);

   void delete(String var1, String var2, String var3, AsyncCallback<Void> var4, InvocationConfig var5);

   Nat get(String var1, String var2, String var3);

   Nat get(String var1, String var2, String var3, InvocationConfig var4);

   void get(String var1, String var2, String var3, AsyncCallback<Nat> var4);

   void get(String var1, String var2, String var3, AsyncCallback<Nat> var4, InvocationConfig var5);

   void update(String var1, String var2, String var3, Nat var4);

   void update(String var1, String var2, String var3, Nat var4, InvocationConfig var5);

   void update(String var1, String var2, String var3, Nat var4, AsyncCallback<Void> var5);

   void update(String var1, String var2, String var3, Nat var4, AsyncCallback<Void> var5, InvocationConfig var6);
}

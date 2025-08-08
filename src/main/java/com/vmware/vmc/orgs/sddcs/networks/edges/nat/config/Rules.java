package com.vmware.vmc.orgs.sddcs.networks.edges.nat.config;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.NatRules;
import com.vmware.vmc.model.Nsxnatrule;

public interface Rules extends Service, RulesTypes {
   void add(String var1, String var2, String var3, NatRules var4);

   void add(String var1, String var2, String var3, NatRules var4, InvocationConfig var5);

   void add(String var1, String var2, String var3, NatRules var4, AsyncCallback<Void> var5);

   void add(String var1, String var2, String var3, NatRules var4, AsyncCallback<Void> var5, InvocationConfig var6);

   void delete(String var1, String var2, String var3, long var4);

   void delete(String var1, String var2, String var3, long var4, InvocationConfig var6);

   void delete(String var1, String var2, String var3, long var4, AsyncCallback<Void> var6);

   void delete(String var1, String var2, String var3, long var4, AsyncCallback<Void> var6, InvocationConfig var7);

   void update(String var1, String var2, String var3, long var4, Nsxnatrule var6);

   void update(String var1, String var2, String var3, long var4, Nsxnatrule var6, InvocationConfig var7);

   void update(String var1, String var2, String var3, long var4, Nsxnatrule var6, AsyncCallback<Void> var7);

   void update(String var1, String var2, String var3, long var4, Nsxnatrule var6, AsyncCallback<Void> var7, InvocationConfig var8);
}

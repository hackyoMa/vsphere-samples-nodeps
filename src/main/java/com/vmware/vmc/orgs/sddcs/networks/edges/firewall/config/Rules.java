package com.vmware.vmc.orgs.sddcs.networks.edges.firewall.config;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.FirewallRules;
import com.vmware.vmc.model.Nsxfirewallrule;

public interface Rules extends Service, RulesTypes {
   void add(String var1, String var2, String var3, FirewallRules var4);

   void add(String var1, String var2, String var3, FirewallRules var4, InvocationConfig var5);

   void add(String var1, String var2, String var3, FirewallRules var4, AsyncCallback<Void> var5);

   void add(String var1, String var2, String var3, FirewallRules var4, AsyncCallback<Void> var5, InvocationConfig var6);

   void delete(String var1, String var2, String var3, long var4);

   void delete(String var1, String var2, String var3, long var4, InvocationConfig var6);

   void delete(String var1, String var2, String var3, long var4, AsyncCallback<Void> var6);

   void delete(String var1, String var2, String var3, long var4, AsyncCallback<Void> var6, InvocationConfig var7);

   Nsxfirewallrule get(String var1, String var2, String var3, long var4);

   Nsxfirewallrule get(String var1, String var2, String var3, long var4, InvocationConfig var6);

   void get(String var1, String var2, String var3, long var4, AsyncCallback<Nsxfirewallrule> var6);

   void get(String var1, String var2, String var3, long var4, AsyncCallback<Nsxfirewallrule> var6, InvocationConfig var7);

   void update(String var1, String var2, String var3, long var4, Nsxfirewallrule var6);

   void update(String var1, String var2, String var3, long var4, Nsxfirewallrule var6, InvocationConfig var7);

   void update(String var1, String var2, String var3, long var4, Nsxfirewallrule var6, AsyncCallback<Void> var7);

   void update(String var1, String var2, String var3, long var4, Nsxfirewallrule var6, AsyncCallback<Void> var7, InvocationConfig var8);
}

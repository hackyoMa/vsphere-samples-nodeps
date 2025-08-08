package com.vmware.vmc.orgs.sddcs.networks.edges.firewall;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.FirewallRuleStats;

public interface Statistics extends Service, StatisticsTypes {
   FirewallRuleStats get(String var1, String var2, String var3, long var4);

   FirewallRuleStats get(String var1, String var2, String var3, long var4, InvocationConfig var6);

   void get(String var1, String var2, String var3, long var4, AsyncCallback<FirewallRuleStats> var6);

   void get(String var1, String var2, String var3, long var4, AsyncCallback<FirewallRuleStats> var6, InvocationConfig var7);
}

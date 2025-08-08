package com.vmware.vmc.orgs.sddcs.networks.edges.l2vpn.config;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.L2vpnStatusAndStats;

public interface Statistics extends Service, StatisticsTypes {
   L2vpnStatusAndStats get(String var1, String var2, String var3);

   L2vpnStatusAndStats get(String var1, String var2, String var3, InvocationConfig var4);

   void get(String var1, String var2, String var3, AsyncCallback<L2vpnStatusAndStats> var4);

   void get(String var1, String var2, String var3, AsyncCallback<L2vpnStatusAndStats> var4, InvocationConfig var5);
}

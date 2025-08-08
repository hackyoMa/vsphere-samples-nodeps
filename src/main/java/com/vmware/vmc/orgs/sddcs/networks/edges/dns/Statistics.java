package com.vmware.vmc.orgs.sddcs.networks.edges.dns;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.DnsStatusAndStats;

public interface Statistics extends Service, StatisticsTypes {
   DnsStatusAndStats get(String var1, String var2, String var3);

   DnsStatusAndStats get(String var1, String var2, String var3, InvocationConfig var4);

   void get(String var1, String var2, String var3, AsyncCallback<DnsStatusAndStats> var4);

   void get(String var1, String var2, String var3, AsyncCallback<DnsStatusAndStats> var4, InvocationConfig var5);
}

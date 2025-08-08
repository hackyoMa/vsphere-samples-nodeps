package com.vmware.vmc.orgs.sddcs.networks.edges.ipsec;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.IpsecStatusAndStats;

public interface Statistics extends Service, StatisticsTypes {
   IpsecStatusAndStats get(String var1, String var2, String var3);

   IpsecStatusAndStats get(String var1, String var2, String var3, InvocationConfig var4);

   void get(String var1, String var2, String var3, AsyncCallback<IpsecStatusAndStats> var4);

   void get(String var1, String var2, String var3, AsyncCallback<IpsecStatusAndStats> var4, InvocationConfig var5);
}

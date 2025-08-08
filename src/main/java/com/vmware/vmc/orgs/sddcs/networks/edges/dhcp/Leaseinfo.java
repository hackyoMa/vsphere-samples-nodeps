package com.vmware.vmc.orgs.sddcs.networks.edges.dhcp;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.DhcpLeases;

public interface Leaseinfo extends Service, LeaseinfoTypes {
   DhcpLeases get(String var1, String var2, String var3);

   DhcpLeases get(String var1, String var2, String var3, InvocationConfig var4);

   void get(String var1, String var2, String var3, AsyncCallback<DhcpLeases> var4);

   void get(String var1, String var2, String var3, AsyncCallback<DhcpLeases> var4, InvocationConfig var5);
}

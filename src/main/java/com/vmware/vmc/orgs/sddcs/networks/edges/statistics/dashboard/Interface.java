package com.vmware.vmc.orgs.sddcs.networks.edges.statistics.dashboard;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.DashboardStatistics;

public interface Interface extends Service, InterfaceTypes {
   DashboardStatistics get(String var1, String var2, String var3, String var4);

   DashboardStatistics get(String var1, String var2, String var3, String var4, InvocationConfig var5);

   void get(String var1, String var2, String var3, String var4, AsyncCallback<DashboardStatistics> var5);

   void get(String var1, String var2, String var3, String var4, AsyncCallback<DashboardStatistics> var5, InvocationConfig var6);
}

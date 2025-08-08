package com.vmware.vmc.orgs.sddcs.networks.edges.statistics.interfaces;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.CbmStatistics;

public interface Internal extends Service, InternalTypes {
   CbmStatistics get(String var1, String var2, String var3, Long var4, Long var5);

   CbmStatistics get(String var1, String var2, String var3, Long var4, Long var5, InvocationConfig var6);

   void get(String var1, String var2, String var3, Long var4, Long var5, AsyncCallback<CbmStatistics> var6);

   void get(String var1, String var2, String var3, Long var4, Long var5, AsyncCallback<CbmStatistics> var6, InvocationConfig var7);
}

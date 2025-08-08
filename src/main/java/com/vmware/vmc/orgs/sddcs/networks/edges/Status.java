package com.vmware.vmc.orgs.sddcs.networks.edges;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.EdgeStatus;

public interface Status extends Service, StatusTypes {
   EdgeStatus get(String var1, String var2, String var3, Boolean var4, Boolean var5);

   EdgeStatus get(String var1, String var2, String var3, Boolean var4, Boolean var5, InvocationConfig var6);

   void get(String var1, String var2, String var3, Boolean var4, Boolean var5, AsyncCallback<EdgeStatus> var6);

   void get(String var1, String var2, String var3, Boolean var4, Boolean var5, AsyncCallback<EdgeStatus> var6, InvocationConfig var7);
}

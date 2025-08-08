package com.vmware.vmc.orgs.sddcs.networks.edges;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Vnics extends Service, VnicsTypes {
   com.vmware.vmc.model.Vnics get(String var1, String var2, String var3);

   com.vmware.vmc.model.Vnics get(String var1, String var2, String var3, InvocationConfig var4);

   void get(String var1, String var2, String var3, AsyncCallback<com.vmware.vmc.model.Vnics> var4);

   void get(String var1, String var2, String var3, AsyncCallback<com.vmware.vmc.model.Vnics> var4, InvocationConfig var5);
}

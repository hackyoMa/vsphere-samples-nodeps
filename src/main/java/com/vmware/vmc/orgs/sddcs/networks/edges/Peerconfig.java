package com.vmware.vmc.orgs.sddcs.networks.edges;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Peerconfig extends Service, PeerconfigTypes {
   Structure get(String var1, String var2, String var3, String var4, String var5, String var6);

   Structure get(String var1, String var2, String var3, String var4, String var5, String var6, InvocationConfig var7);

   void get(String var1, String var2, String var3, String var4, String var5, String var6, AsyncCallback<Structure> var7);

   void get(String var1, String var2, String var3, String var4, String var5, String var6, AsyncCallback<Structure> var7, InvocationConfig var8);
}

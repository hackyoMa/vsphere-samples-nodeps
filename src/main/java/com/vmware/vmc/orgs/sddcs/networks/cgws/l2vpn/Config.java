package com.vmware.vmc.orgs.sddcs.networks.cgws.l2vpn;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.Nsxl2vpn;

public interface Config extends Service, ConfigTypes {
   void delete(String var1, String var2, String var3);

   void delete(String var1, String var2, String var3, InvocationConfig var4);

   void delete(String var1, String var2, String var3, AsyncCallback<Void> var4);

   void delete(String var1, String var2, String var3, AsyncCallback<Void> var4, InvocationConfig var5);

   Nsxl2vpn get(String var1, String var2, String var3, Boolean var4);

   Nsxl2vpn get(String var1, String var2, String var3, Boolean var4, InvocationConfig var5);

   void get(String var1, String var2, String var3, Boolean var4, AsyncCallback<Nsxl2vpn> var5);

   void get(String var1, String var2, String var3, Boolean var4, AsyncCallback<Nsxl2vpn> var5, InvocationConfig var6);

   void update(String var1, String var2, String var3, Nsxl2vpn var4);

   void update(String var1, String var2, String var3, Nsxl2vpn var4, InvocationConfig var5);

   void update(String var1, String var2, String var3, Nsxl2vpn var4, AsyncCallback<Void> var5);

   void update(String var1, String var2, String var3, Nsxl2vpn var4, AsyncCallback<Void> var5, InvocationConfig var6);
}

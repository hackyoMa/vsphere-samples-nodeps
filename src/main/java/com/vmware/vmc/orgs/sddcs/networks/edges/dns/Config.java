package com.vmware.vmc.orgs.sddcs.networks.edges.dns;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.DnsConfig;

public interface Config extends Service, ConfigTypes {
   void create(String var1, String var2, String var3, boolean var4);

   void create(String var1, String var2, String var3, boolean var4, InvocationConfig var5);

   void create(String var1, String var2, String var3, boolean var4, AsyncCallback<Void> var5);

   void create(String var1, String var2, String var3, boolean var4, AsyncCallback<Void> var5, InvocationConfig var6);

   void delete(String var1, String var2, String var3);

   void delete(String var1, String var2, String var3, InvocationConfig var4);

   void delete(String var1, String var2, String var3, AsyncCallback<Void> var4);

   void delete(String var1, String var2, String var3, AsyncCallback<Void> var4, InvocationConfig var5);

   DnsConfig get(String var1, String var2, String var3);

   DnsConfig get(String var1, String var2, String var3, InvocationConfig var4);

   void get(String var1, String var2, String var3, AsyncCallback<DnsConfig> var4);

   void get(String var1, String var2, String var3, AsyncCallback<DnsConfig> var4, InvocationConfig var5);

   void update(String var1, String var2, String var3, DnsConfig var4);

   void update(String var1, String var2, String var3, DnsConfig var4, InvocationConfig var5);

   void update(String var1, String var2, String var3, DnsConfig var4, AsyncCallback<Void> var5);

   void update(String var1, String var2, String var3, DnsConfig var4, AsyncCallback<Void> var5, InvocationConfig var6);
}

package com.vmware.vmc.orgs.sddcs.networks;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.DataPageSddcNetwork;
import com.vmware.vmc.model.SddcNetwork;

public interface Logical extends Service, LogicalTypes {
   void create(String var1, String var2, SddcNetwork var3);

   void create(String var1, String var2, SddcNetwork var3, InvocationConfig var4);

   void create(String var1, String var2, SddcNetwork var3, AsyncCallback<Void> var4);

   void create(String var1, String var2, SddcNetwork var3, AsyncCallback<Void> var4, InvocationConfig var5);

   void delete(String var1, String var2, String var3);

   void delete(String var1, String var2, String var3, InvocationConfig var4);

   void delete(String var1, String var2, String var3, AsyncCallback<Void> var4);

   void delete(String var1, String var2, String var3, AsyncCallback<Void> var4, InvocationConfig var5);

   SddcNetwork get(String var1, String var2, String var3);

   SddcNetwork get(String var1, String var2, String var3, InvocationConfig var4);

   void get(String var1, String var2, String var3, AsyncCallback<SddcNetwork> var4);

   void get(String var1, String var2, String var3, AsyncCallback<SddcNetwork> var4, InvocationConfig var5);

   DataPageSddcNetwork get0(String var1, String var2, Long var3, Long var4, String var5, Boolean var6);

   DataPageSddcNetwork get0(String var1, String var2, Long var3, Long var4, String var5, Boolean var6, InvocationConfig var7);

   void get0(String var1, String var2, Long var3, Long var4, String var5, Boolean var6, AsyncCallback<DataPageSddcNetwork> var7);

   void get0(String var1, String var2, Long var3, Long var4, String var5, Boolean var6, AsyncCallback<DataPageSddcNetwork> var7, InvocationConfig var8);

   void update(String var1, String var2, String var3, SddcNetwork var4);

   void update(String var1, String var2, String var3, SddcNetwork var4, InvocationConfig var5);

   void update(String var1, String var2, String var3, SddcNetwork var4, AsyncCallback<Void> var5);

   void update(String var1, String var2, String var3, SddcNetwork var4, AsyncCallback<Void> var5, InvocationConfig var6);
}

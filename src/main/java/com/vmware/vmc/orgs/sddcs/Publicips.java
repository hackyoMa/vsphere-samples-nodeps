package com.vmware.vmc.orgs.sddcs;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.SddcAllocatePublicIpSpec;
import com.vmware.vmc.model.SddcPublicIp;
import com.vmware.vmc.model.Task;
import java.util.List;

public interface Publicips extends Service, PublicipsTypes {
   Task create(String var1, String var2, SddcAllocatePublicIpSpec var3);

   Task create(String var1, String var2, SddcAllocatePublicIpSpec var3, InvocationConfig var4);

   void create(String var1, String var2, SddcAllocatePublicIpSpec var3, AsyncCallback<Task> var4);

   void create(String var1, String var2, SddcAllocatePublicIpSpec var3, AsyncCallback<Task> var4, InvocationConfig var5);

   Task delete(String var1, String var2, String var3);

   Task delete(String var1, String var2, String var3, InvocationConfig var4);

   void delete(String var1, String var2, String var3, AsyncCallback<Task> var4);

   void delete(String var1, String var2, String var3, AsyncCallback<Task> var4, InvocationConfig var5);

   SddcPublicIp get(String var1, String var2, String var3);

   SddcPublicIp get(String var1, String var2, String var3, InvocationConfig var4);

   void get(String var1, String var2, String var3, AsyncCallback<SddcPublicIp> var4);

   void get(String var1, String var2, String var3, AsyncCallback<SddcPublicIp> var4, InvocationConfig var5);

   List<SddcPublicIp> list(String var1, String var2);

   List<SddcPublicIp> list(String var1, String var2, InvocationConfig var3);

   void list(String var1, String var2, AsyncCallback<List<SddcPublicIp>> var3);

   void list(String var1, String var2, AsyncCallback<List<SddcPublicIp>> var3, InvocationConfig var4);

   Task update(String var1, String var2, String var3, String var4, SddcPublicIp var5);

   Task update(String var1, String var2, String var3, String var4, SddcPublicIp var5, InvocationConfig var6);

   void update(String var1, String var2, String var3, String var4, SddcPublicIp var5, AsyncCallback<Task> var6);

   void update(String var1, String var2, String var3, String var4, SddcPublicIp var5, AsyncCallback<Task> var6, InvocationConfig var7);
}

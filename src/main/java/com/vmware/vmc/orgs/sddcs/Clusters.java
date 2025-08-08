package com.vmware.vmc.orgs.sddcs;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.ClusterConfig;
import com.vmware.vmc.model.Task;

public interface Clusters extends Service, ClustersTypes {
   Task create(String var1, String var2, ClusterConfig var3);

   Task create(String var1, String var2, ClusterConfig var3, InvocationConfig var4);

   void create(String var1, String var2, ClusterConfig var3, AsyncCallback<Task> var4);

   void create(String var1, String var2, ClusterConfig var3, AsyncCallback<Task> var4, InvocationConfig var5);

   Task delete(String var1, String var2, String var3);

   Task delete(String var1, String var2, String var3, InvocationConfig var4);

   void delete(String var1, String var2, String var3, AsyncCallback<Task> var4);

   void delete(String var1, String var2, String var3, AsyncCallback<Task> var4, InvocationConfig var5);
}

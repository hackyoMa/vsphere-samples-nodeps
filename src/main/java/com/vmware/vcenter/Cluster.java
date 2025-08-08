package com.vmware.vcenter;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Cluster extends Service, ClusterTypes {
   List<ClusterTypes.Summary> list(ClusterTypes.FilterSpec var1);

   List<ClusterTypes.Summary> list(ClusterTypes.FilterSpec var1, InvocationConfig var2);

   void list(ClusterTypes.FilterSpec var1, AsyncCallback<List<ClusterTypes.Summary>> var2);

   void list(ClusterTypes.FilterSpec var1, AsyncCallback<List<ClusterTypes.Summary>> var2, InvocationConfig var3);

   ClusterTypes.Info get(String var1);

   ClusterTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<ClusterTypes.Info> var2);

   void get(String var1, AsyncCallback<ClusterTypes.Info> var2, InvocationConfig var3);
}

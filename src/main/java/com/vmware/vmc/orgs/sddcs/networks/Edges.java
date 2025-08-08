package com.vmware.vmc.orgs.sddcs.networks;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.PagedEdgeList;

public interface Edges extends Service, EdgesTypes {
   PagedEdgeList get(String var1, String var2, String var3, String var4, Long var5, Long var6, Boolean var7, String var8, String var9, String var10);

   PagedEdgeList get(String var1, String var2, String var3, String var4, Long var5, Long var6, Boolean var7, String var8, String var9, String var10, InvocationConfig var11);

   void get(String var1, String var2, String var3, String var4, Long var5, Long var6, Boolean var7, String var8, String var9, String var10, AsyncCallback<PagedEdgeList> var11);

   void get(String var1, String var2, String var3, String var4, Long var5, Long var6, Boolean var7, String var8, String var9, String var10, AsyncCallback<PagedEdgeList> var11, InvocationConfig var12);
}

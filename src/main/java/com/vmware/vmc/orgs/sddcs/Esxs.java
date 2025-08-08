package com.vmware.vmc.orgs.sddcs;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.EsxConfig;
import com.vmware.vmc.model.Task;

public interface Esxs extends Service, EsxsTypes {
   Task create(String var1, String var2, EsxConfig var3, String var4);

   Task create(String var1, String var2, EsxConfig var3, String var4, InvocationConfig var5);

   void create(String var1, String var2, EsxConfig var3, String var4, AsyncCallback<Task> var5);

   void create(String var1, String var2, EsxConfig var3, String var4, AsyncCallback<Task> var5, InvocationConfig var6);
}

package com.vmware.vmc.orgs.sddcs;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.Task;

public interface ScaleUp extends Service, ScaleUpTypes {
   Task create(String var1, String var2);

   Task create(String var1, String var2, InvocationConfig var3);

   void create(String var1, String var2, AsyncCallback<Task> var3);

   void create(String var1, String var2, AsyncCallback<Task> var3, InvocationConfig var4);
}

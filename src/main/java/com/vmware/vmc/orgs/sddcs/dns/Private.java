package com.vmware.vmc.orgs.sddcs.dns;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.Task;

public interface Private extends Service, PrivateTypes {
   Task update(String var1, String var2);

   Task update(String var1, String var2, InvocationConfig var3);

   void update(String var1, String var2, AsyncCallback<Task> var3);

   void update(String var1, String var2, AsyncCallback<Task> var3, InvocationConfig var4);
}

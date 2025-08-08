package com.vmware.vcenter.hvc.links;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Sync extends Service, SyncTypes {
   void reset(String var1);

   void reset(String var1, InvocationConfig var2);

   void reset(String var1, AsyncCallback<Void> var2);

   void reset(String var1, AsyncCallback<Void> var2, InvocationConfig var3);
}

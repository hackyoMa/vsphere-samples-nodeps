package com.vmware.vcenter.deployment.install;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vcenter.deployment.CheckInfo;
import com.vmware.vcenter.deployment.RemotePscSpec;

public interface RemotePsc extends Service, RemotePscTypes {
   CheckInfo check(RemotePscSpec var1);

   CheckInfo check(RemotePscSpec var1, InvocationConfig var2);

   void check(RemotePscSpec var1, AsyncCallback<CheckInfo> var2);

   void check(RemotePscSpec var1, AsyncCallback<CheckInfo> var2, InvocationConfig var3);
}

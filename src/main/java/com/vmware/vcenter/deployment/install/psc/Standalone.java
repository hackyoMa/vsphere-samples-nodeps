package com.vmware.vcenter.deployment.install.psc;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vcenter.deployment.CheckInfo;
import com.vmware.vcenter.deployment.StandalonePscSpec;

public interface Standalone extends Service, StandaloneTypes {
   CheckInfo check(StandalonePscSpec var1);

   CheckInfo check(StandalonePscSpec var1, InvocationConfig var2);

   void check(StandalonePscSpec var1, AsyncCallback<CheckInfo> var2);

   void check(StandalonePscSpec var1, AsyncCallback<CheckInfo> var2, InvocationConfig var3);
}

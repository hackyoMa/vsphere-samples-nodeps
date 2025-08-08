package com.vmware.vcenter.deployment.install.psc;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vcenter.deployment.CheckInfo;
import com.vmware.vcenter.deployment.ReplicatedPscSpec;

public interface Replicated extends Service, ReplicatedTypes {
   CheckInfo check(ReplicatedPscSpec var1);

   CheckInfo check(ReplicatedPscSpec var1, InvocationConfig var2);

   void check(ReplicatedPscSpec var1, AsyncCallback<CheckInfo> var2);

   void check(ReplicatedPscSpec var1, AsyncCallback<CheckInfo> var2, InvocationConfig var3);
}

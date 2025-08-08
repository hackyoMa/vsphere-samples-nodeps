package com.vmware.appliance;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Recovery extends Service, RecoveryTypes {
   RecoveryTypes.Info get();

   RecoveryTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<RecoveryTypes.Info> var1);

   void get(AsyncCallback<RecoveryTypes.Info> var1, InvocationConfig var2);
}

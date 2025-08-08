package com.vmware.vcenter.system_config;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vcenter.deployment.RemotePscSpec;

public interface PscRegistration extends Service, PscRegistrationTypes {
   PscRegistrationTypes.Info get();

   PscRegistrationTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<PscRegistrationTypes.Info> var1);

   void get(AsyncCallback<PscRegistrationTypes.Info> var1, InvocationConfig var2);

   void repoint(RemotePscSpec var1);

   void repoint(RemotePscSpec var1, InvocationConfig var2);

   void repoint(RemotePscSpec var1, AsyncCallback<Void> var2);

   void repoint(RemotePscSpec var1, AsyncCallback<Void> var2, InvocationConfig var3);
}

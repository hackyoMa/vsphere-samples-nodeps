package com.vmware.vcenter;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Deployment extends Service, DeploymentTypes {
   DeploymentTypes.Info get();

   DeploymentTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<DeploymentTypes.Info> var1);

   void get(AsyncCallback<DeploymentTypes.Info> var1, InvocationConfig var2);

   void rollback();

   void rollback(InvocationConfig var1);

   void rollback(AsyncCallback<Void> var1);

   void rollback(AsyncCallback<Void> var1, InvocationConfig var2);
}

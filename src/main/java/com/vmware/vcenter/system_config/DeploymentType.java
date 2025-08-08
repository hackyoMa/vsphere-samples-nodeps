package com.vmware.vcenter.system_config;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface DeploymentType extends Service, DeploymentTypeTypes {
   DeploymentTypeTypes.Info get();

   DeploymentTypeTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<DeploymentTypeTypes.Info> var1);

   void get(AsyncCallback<DeploymentTypeTypes.Info> var1, InvocationConfig var2);

   void reconfigure(DeploymentTypeTypes.ReconfigureSpec var1);

   void reconfigure(DeploymentTypeTypes.ReconfigureSpec var1, InvocationConfig var2);

   void reconfigure(DeploymentTypeTypes.ReconfigureSpec var1, AsyncCallback<Void> var2);

   void reconfigure(DeploymentTypeTypes.ReconfigureSpec var1, AsyncCallback<Void> var2, InvocationConfig var3);
}

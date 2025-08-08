package com.vmware.vcenter.ovf;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface LibraryItem extends Service, LibraryItemTypes {
   LibraryItemTypes.DeploymentResult deploy(String var1, String var2, LibraryItemTypes.DeploymentTarget var3, LibraryItemTypes.ResourcePoolDeploymentSpec var4);

   LibraryItemTypes.DeploymentResult deploy(String var1, String var2, LibraryItemTypes.DeploymentTarget var3, LibraryItemTypes.ResourcePoolDeploymentSpec var4, InvocationConfig var5);

   void deploy(String var1, String var2, LibraryItemTypes.DeploymentTarget var3, LibraryItemTypes.ResourcePoolDeploymentSpec var4, AsyncCallback<LibraryItemTypes.DeploymentResult> var5);

   void deploy(String var1, String var2, LibraryItemTypes.DeploymentTarget var3, LibraryItemTypes.ResourcePoolDeploymentSpec var4, AsyncCallback<LibraryItemTypes.DeploymentResult> var5, InvocationConfig var6);

   LibraryItemTypes.OvfSummary filter(String var1, LibraryItemTypes.DeploymentTarget var2);

   LibraryItemTypes.OvfSummary filter(String var1, LibraryItemTypes.DeploymentTarget var2, InvocationConfig var3);

   void filter(String var1, LibraryItemTypes.DeploymentTarget var2, AsyncCallback<LibraryItemTypes.OvfSummary> var3);

   void filter(String var1, LibraryItemTypes.DeploymentTarget var2, AsyncCallback<LibraryItemTypes.OvfSummary> var3, InvocationConfig var4);

   LibraryItemTypes.CreateResult create(String var1, LibraryItemTypes.DeployableIdentity var2, LibraryItemTypes.CreateTarget var3, LibraryItemTypes.CreateSpec var4);

   LibraryItemTypes.CreateResult create(String var1, LibraryItemTypes.DeployableIdentity var2, LibraryItemTypes.CreateTarget var3, LibraryItemTypes.CreateSpec var4, InvocationConfig var5);

   void create(String var1, LibraryItemTypes.DeployableIdentity var2, LibraryItemTypes.CreateTarget var3, LibraryItemTypes.CreateSpec var4, AsyncCallback<LibraryItemTypes.CreateResult> var5);

   void create(String var1, LibraryItemTypes.DeployableIdentity var2, LibraryItemTypes.CreateTarget var3, LibraryItemTypes.CreateSpec var4, AsyncCallback<LibraryItemTypes.CreateResult> var5, InvocationConfig var6);
}

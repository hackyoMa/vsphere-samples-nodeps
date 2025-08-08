package com.vmware.vmc.orgs.account_link;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.AwsCompatibleSubnets;
import com.vmware.vmc.model.AwsSubnet;

public interface CompatibleSubnets extends Service, CompatibleSubnetsTypes {
   AwsCompatibleSubnets get(String var1, String var2, String var3);

   AwsCompatibleSubnets get(String var1, String var2, String var3, InvocationConfig var4);

   void get(String var1, String var2, String var3, AsyncCallback<AwsCompatibleSubnets> var4);

   void get(String var1, String var2, String var3, AsyncCallback<AwsCompatibleSubnets> var4, InvocationConfig var5);

   AwsSubnet post(String var1);

   AwsSubnet post(String var1, InvocationConfig var2);

   void post(String var1, AsyncCallback<AwsSubnet> var2);

   void post(String var1, AsyncCallback<AwsSubnet> var2, InvocationConfig var3);
}

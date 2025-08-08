package com.vmware.vmc.orgs.account_link;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.AwsSubnet;
import com.vmware.vmc.model.Task;

public interface CompatibleSubnetsAsync extends Service, CompatibleSubnetsAsyncTypes {
   Task get(String var1, String var2, String var3);

   Task get(String var1, String var2, String var3, InvocationConfig var4);

   void get(String var1, String var2, String var3, AsyncCallback<Task> var4);

   void get(String var1, String var2, String var3, AsyncCallback<Task> var4, InvocationConfig var5);

   Task post(AwsSubnet var1, String var2);

   Task post(AwsSubnet var1, String var2, InvocationConfig var3);

   void post(AwsSubnet var1, String var2, AsyncCallback<Task> var3);

   void post(AwsSubnet var1, String var2, AsyncCallback<Task> var3, InvocationConfig var4);
}

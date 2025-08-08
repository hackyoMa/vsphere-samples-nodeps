package com.vmware.vmc.orgs;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.AwsCloudProvider;
import java.util.List;

public interface Providers extends Service, ProvidersTypes {
   List<AwsCloudProvider> list(String var1);

   List<AwsCloudProvider> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<AwsCloudProvider>> var2);

   void list(String var1, AsyncCallback<List<AwsCloudProvider>> var2, InvocationConfig var3);
}

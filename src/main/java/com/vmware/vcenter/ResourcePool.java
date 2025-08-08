package com.vmware.vcenter;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface ResourcePool extends Service, ResourcePoolTypes {
   ResourcePoolTypes.Info get(String var1);

   ResourcePoolTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<ResourcePoolTypes.Info> var2);

   void get(String var1, AsyncCallback<ResourcePoolTypes.Info> var2, InvocationConfig var3);

   List<ResourcePoolTypes.Summary> list(ResourcePoolTypes.FilterSpec var1);

   List<ResourcePoolTypes.Summary> list(ResourcePoolTypes.FilterSpec var1, InvocationConfig var2);

   void list(ResourcePoolTypes.FilterSpec var1, AsyncCallback<List<ResourcePoolTypes.Summary>> var2);

   void list(ResourcePoolTypes.FilterSpec var1, AsyncCallback<List<ResourcePoolTypes.Summary>> var2, InvocationConfig var3);
}

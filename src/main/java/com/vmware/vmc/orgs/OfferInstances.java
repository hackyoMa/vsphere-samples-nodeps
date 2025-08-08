package com.vmware.vmc.orgs;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.OfferInstancesHolder;

public interface OfferInstances extends Service, OfferInstancesTypes {
   OfferInstancesHolder list(String var1, String var2, String var3);

   OfferInstancesHolder list(String var1, String var2, String var3, InvocationConfig var4);

   void list(String var1, String var2, String var3, AsyncCallback<OfferInstancesHolder> var4);

   void list(String var1, String var2, String var3, AsyncCallback<OfferInstancesHolder> var4, InvocationConfig var5);
}

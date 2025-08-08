package com.vmware.appliance.update;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Staged extends Service, StagedTypes {
   StagedTypes.Info get();

   StagedTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<StagedTypes.Info> var1);

   void get(AsyncCallback<StagedTypes.Info> var1, InvocationConfig var2);

   void delete();

   void delete(InvocationConfig var1);

   void delete(AsyncCallback<Void> var1);

   void delete(AsyncCallback<Void> var1, InvocationConfig var2);
}

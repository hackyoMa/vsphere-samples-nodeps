package com.vmware.vcenter.inventory;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;
import java.util.Map;

public interface Datastore extends Service, DatastoreTypes {
   Map<String, DatastoreTypes.Info> find(List<String> var1);

   Map<String, DatastoreTypes.Info> find(List<String> var1, InvocationConfig var2);

   void find(List<String> var1, AsyncCallback<Map<String, DatastoreTypes.Info>> var2);

   void find(List<String> var1, AsyncCallback<Map<String, DatastoreTypes.Info>> var2, InvocationConfig var3);
}

package com.vmware.vcenter;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Datastore extends Service, DatastoreTypes {
   DatastoreTypes.Info get(String var1);

   DatastoreTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<DatastoreTypes.Info> var2);

   void get(String var1, AsyncCallback<DatastoreTypes.Info> var2, InvocationConfig var3);

   List<DatastoreTypes.Summary> list(DatastoreTypes.FilterSpec var1);

   List<DatastoreTypes.Summary> list(DatastoreTypes.FilterSpec var1, InvocationConfig var2);

   void list(DatastoreTypes.FilterSpec var1, AsyncCallback<List<DatastoreTypes.Summary>> var2);

   void list(DatastoreTypes.FilterSpec var1, AsyncCallback<List<DatastoreTypes.Summary>> var2, InvocationConfig var3);
}

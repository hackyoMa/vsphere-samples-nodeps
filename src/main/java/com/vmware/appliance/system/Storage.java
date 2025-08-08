package com.vmware.appliance.system;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;
import java.util.Map;

public interface Storage extends Service, StorageTypes {
   List<StorageTypes.StorageMapping> list();

   List<StorageTypes.StorageMapping> list(InvocationConfig var1);

   void list(AsyncCallback<List<StorageTypes.StorageMapping>> var1);

   void list(AsyncCallback<List<StorageTypes.StorageMapping>> var1, InvocationConfig var2);

   void resize();

   void resize(InvocationConfig var1);

   void resize(AsyncCallback<Void> var1);

   void resize(AsyncCallback<Void> var1, InvocationConfig var2);

   Map<String, StorageTypes.StorageChange> resizeEx();

   Map<String, StorageTypes.StorageChange> resizeEx(InvocationConfig var1);

   void resizeEx(AsyncCallback<Map<String, StorageTypes.StorageChange>> var1);

   void resizeEx(AsyncCallback<Map<String, StorageTypes.StorageChange>> var1, InvocationConfig var2);
}

package com.vmware.vcenter;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Datacenter extends Service, DatacenterTypes {
   String create(DatacenterTypes.CreateSpec var1);

   String create(DatacenterTypes.CreateSpec var1, InvocationConfig var2);

   void create(DatacenterTypes.CreateSpec var1, AsyncCallback<String> var2);

   void create(DatacenterTypes.CreateSpec var1, AsyncCallback<String> var2, InvocationConfig var3);

   void delete(String var1, Boolean var2);

   void delete(String var1, Boolean var2, InvocationConfig var3);

   void delete(String var1, Boolean var2, AsyncCallback<Void> var3);

   void delete(String var1, Boolean var2, AsyncCallback<Void> var3, InvocationConfig var4);

   List<DatacenterTypes.Summary> list(DatacenterTypes.FilterSpec var1);

   List<DatacenterTypes.Summary> list(DatacenterTypes.FilterSpec var1, InvocationConfig var2);

   void list(DatacenterTypes.FilterSpec var1, AsyncCallback<List<DatacenterTypes.Summary>> var2);

   void list(DatacenterTypes.FilterSpec var1, AsyncCallback<List<DatacenterTypes.Summary>> var2, InvocationConfig var3);

   DatacenterTypes.Info get(String var1);

   DatacenterTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<DatacenterTypes.Info> var2);

   void get(String var1, AsyncCallback<DatacenterTypes.Info> var2, InvocationConfig var3);
}

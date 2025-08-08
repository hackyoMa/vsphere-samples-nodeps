package com.vmware.vcenter;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface VM extends Service, VMTypes {
   String create(VMTypes.CreateSpec var1);

   String create(VMTypes.CreateSpec var1, InvocationConfig var2);

   void create(VMTypes.CreateSpec var1, AsyncCallback<String> var2);

   void create(VMTypes.CreateSpec var1, AsyncCallback<String> var2, InvocationConfig var3);

   VMTypes.Info get(String var1);

   VMTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<VMTypes.Info> var2);

   void get(String var1, AsyncCallback<VMTypes.Info> var2, InvocationConfig var3);

   void delete(String var1);

   void delete(String var1, InvocationConfig var2);

   void delete(String var1, AsyncCallback<Void> var2);

   void delete(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   List<VMTypes.Summary> list(VMTypes.FilterSpec var1);

   List<VMTypes.Summary> list(VMTypes.FilterSpec var1, InvocationConfig var2);

   void list(VMTypes.FilterSpec var1, AsyncCallback<List<VMTypes.Summary>> var2);

   void list(VMTypes.FilterSpec var1, AsyncCallback<List<VMTypes.Summary>> var2, InvocationConfig var3);
}

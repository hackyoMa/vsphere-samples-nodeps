package com.vmware.vcenter.vm.hardware;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Disk extends Service, DiskTypes {
   List<DiskTypes.Summary> list(String var1);

   List<DiskTypes.Summary> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<DiskTypes.Summary>> var2);

   void list(String var1, AsyncCallback<List<DiskTypes.Summary>> var2, InvocationConfig var3);

   DiskTypes.Info get(String var1, String var2);

   DiskTypes.Info get(String var1, String var2, InvocationConfig var3);

   void get(String var1, String var2, AsyncCallback<DiskTypes.Info> var3);

   void get(String var1, String var2, AsyncCallback<DiskTypes.Info> var3, InvocationConfig var4);

   String create(String var1, DiskTypes.CreateSpec var2);

   String create(String var1, DiskTypes.CreateSpec var2, InvocationConfig var3);

   void create(String var1, DiskTypes.CreateSpec var2, AsyncCallback<String> var3);

   void create(String var1, DiskTypes.CreateSpec var2, AsyncCallback<String> var3, InvocationConfig var4);

   void update(String var1, String var2, DiskTypes.UpdateSpec var3);

   void update(String var1, String var2, DiskTypes.UpdateSpec var3, InvocationConfig var4);

   void update(String var1, String var2, DiskTypes.UpdateSpec var3, AsyncCallback<Void> var4);

   void update(String var1, String var2, DiskTypes.UpdateSpec var3, AsyncCallback<Void> var4, InvocationConfig var5);

   void delete(String var1, String var2);

   void delete(String var1, String var2, InvocationConfig var3);

   void delete(String var1, String var2, AsyncCallback<Void> var3);

   void delete(String var1, String var2, AsyncCallback<Void> var3, InvocationConfig var4);
}

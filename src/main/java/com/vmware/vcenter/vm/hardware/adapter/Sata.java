package com.vmware.vcenter.vm.hardware.adapter;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Sata extends Service, SataTypes {
   List<SataTypes.Summary> list(String var1);

   List<SataTypes.Summary> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<SataTypes.Summary>> var2);

   void list(String var1, AsyncCallback<List<SataTypes.Summary>> var2, InvocationConfig var3);

   SataTypes.Info get(String var1, String var2);

   SataTypes.Info get(String var1, String var2, InvocationConfig var3);

   void get(String var1, String var2, AsyncCallback<SataTypes.Info> var3);

   void get(String var1, String var2, AsyncCallback<SataTypes.Info> var3, InvocationConfig var4);

   String create(String var1, SataTypes.CreateSpec var2);

   String create(String var1, SataTypes.CreateSpec var2, InvocationConfig var3);

   void create(String var1, SataTypes.CreateSpec var2, AsyncCallback<String> var3);

   void create(String var1, SataTypes.CreateSpec var2, AsyncCallback<String> var3, InvocationConfig var4);

   void delete(String var1, String var2);

   void delete(String var1, String var2, InvocationConfig var3);

   void delete(String var1, String var2, AsyncCallback<Void> var3);

   void delete(String var1, String var2, AsyncCallback<Void> var3, InvocationConfig var4);
}

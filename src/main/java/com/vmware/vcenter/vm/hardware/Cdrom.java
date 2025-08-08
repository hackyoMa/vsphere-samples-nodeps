package com.vmware.vcenter.vm.hardware;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Cdrom extends Service, CdromTypes {
   List<CdromTypes.Summary> list(String var1);

   List<CdromTypes.Summary> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<CdromTypes.Summary>> var2);

   void list(String var1, AsyncCallback<List<CdromTypes.Summary>> var2, InvocationConfig var3);

   CdromTypes.Info get(String var1, String var2);

   CdromTypes.Info get(String var1, String var2, InvocationConfig var3);

   void get(String var1, String var2, AsyncCallback<CdromTypes.Info> var3);

   void get(String var1, String var2, AsyncCallback<CdromTypes.Info> var3, InvocationConfig var4);

   String create(String var1, CdromTypes.CreateSpec var2);

   String create(String var1, CdromTypes.CreateSpec var2, InvocationConfig var3);

   void create(String var1, CdromTypes.CreateSpec var2, AsyncCallback<String> var3);

   void create(String var1, CdromTypes.CreateSpec var2, AsyncCallback<String> var3, InvocationConfig var4);

   void update(String var1, String var2, CdromTypes.UpdateSpec var3);

   void update(String var1, String var2, CdromTypes.UpdateSpec var3, InvocationConfig var4);

   void update(String var1, String var2, CdromTypes.UpdateSpec var3, AsyncCallback<Void> var4);

   void update(String var1, String var2, CdromTypes.UpdateSpec var3, AsyncCallback<Void> var4, InvocationConfig var5);

   void delete(String var1, String var2);

   void delete(String var1, String var2, InvocationConfig var3);

   void delete(String var1, String var2, AsyncCallback<Void> var3);

   void delete(String var1, String var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void connect(String var1, String var2);

   void connect(String var1, String var2, InvocationConfig var3);

   void connect(String var1, String var2, AsyncCallback<Void> var3);

   void connect(String var1, String var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void disconnect(String var1, String var2);

   void disconnect(String var1, String var2, InvocationConfig var3);

   void disconnect(String var1, String var2, AsyncCallback<Void> var3);

   void disconnect(String var1, String var2, AsyncCallback<Void> var3, InvocationConfig var4);
}

package com.vmware.vcenter.hvc.links.sync;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Providers extends Service, ProvidersTypes {
   List<ProvidersTypes.Summary> list(String var1);

   List<ProvidersTypes.Summary> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<ProvidersTypes.Summary>> var2);

   void list(String var1, AsyncCallback<List<ProvidersTypes.Summary>> var2, InvocationConfig var3);

   ProvidersTypes.Info get(String var1, String var2);

   ProvidersTypes.Info get(String var1, String var2, InvocationConfig var3);

   void get(String var1, String var2, AsyncCallback<ProvidersTypes.Info> var3);

   void get(String var1, String var2, AsyncCallback<ProvidersTypes.Info> var3, InvocationConfig var4);

   void start(String var1, String var2);

   void start(String var1, String var2, InvocationConfig var3);

   void start(String var1, String var2, AsyncCallback<Void> var3);

   void start(String var1, String var2, AsyncCallback<Void> var3, InvocationConfig var4);
}

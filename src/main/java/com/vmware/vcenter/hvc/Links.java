package com.vmware.vcenter.hvc;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Links extends Service, LinksTypes {
   String create(LinksTypes.CreateSpec var1);

   String create(LinksTypes.CreateSpec var1, InvocationConfig var2);

   void create(LinksTypes.CreateSpec var1, AsyncCallback<String> var2);

   void create(LinksTypes.CreateSpec var1, AsyncCallback<String> var2, InvocationConfig var3);

   void delete(String var1);

   void delete(String var1, InvocationConfig var2);

   void delete(String var1, AsyncCallback<Void> var2);

   void delete(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   List<LinksTypes.Summary> list();

   List<LinksTypes.Summary> list(InvocationConfig var1);

   void list(AsyncCallback<List<LinksTypes.Summary>> var1);

   void list(AsyncCallback<List<LinksTypes.Summary>> var1, InvocationConfig var2);
}

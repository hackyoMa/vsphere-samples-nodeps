package com.vmware.vmc;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.Organization;
import java.util.List;

public interface Orgs extends Service, OrgsTypes {
   Organization get(String var1);

   Organization get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<Organization> var2);

   void get(String var1, AsyncCallback<Organization> var2, InvocationConfig var3);

   List<Organization> list();

   List<Organization> list(InvocationConfig var1);

   void list(AsyncCallback<List<Organization>> var1);

   void list(AsyncCallback<List<Organization>> var1, InvocationConfig var2);
}

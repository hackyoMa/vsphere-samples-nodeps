package com.vmware.vmc.orgs;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.AwsSddcConfig;
import com.vmware.vmc.model.Sddc;
import com.vmware.vmc.model.Task;
import java.util.List;

public interface Sddcs extends Service, SddcsTypes {
   Task create(String var1, AwsSddcConfig var2);

   Task create(String var1, AwsSddcConfig var2, InvocationConfig var3);

   void create(String var1, AwsSddcConfig var2, AsyncCallback<Task> var3);

   void create(String var1, AwsSddcConfig var2, AsyncCallback<Task> var3, InvocationConfig var4);

   Task delete(String var1, String var2);

   Task delete(String var1, String var2, InvocationConfig var3);

   void delete(String var1, String var2, AsyncCallback<Task> var3);

   void delete(String var1, String var2, AsyncCallback<Task> var3, InvocationConfig var4);

   Sddc get(String var1, String var2);

   Sddc get(String var1, String var2, InvocationConfig var3);

   void get(String var1, String var2, AsyncCallback<Sddc> var3);

   void get(String var1, String var2, AsyncCallback<Sddc> var3, InvocationConfig var4);

   List<Sddc> list(String var1);

   List<Sddc> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<Sddc>> var2);

   void list(String var1, AsyncCallback<List<Sddc>> var2, InvocationConfig var3);
}

package com.vmware.vmc.orgs;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.Task;
import java.util.List;

public interface Tasks extends Service, TasksTypes {
   Task get(String var1, String var2);

   Task get(String var1, String var2, InvocationConfig var3);

   void get(String var1, String var2, AsyncCallback<Task> var3);

   void get(String var1, String var2, AsyncCallback<Task> var3, InvocationConfig var4);

   List<Task> list(String var1, String var2);

   List<Task> list(String var1, String var2, InvocationConfig var3);

   void list(String var1, String var2, AsyncCallback<List<Task>> var3);

   void list(String var1, String var2, AsyncCallback<List<Task>> var3, InvocationConfig var4);

   Task update(String var1, String var2, String var3);

   Task update(String var1, String var2, String var3, InvocationConfig var4);

   void update(String var1, String var2, String var3, AsyncCallback<Task> var4);

   void update(String var1, String var2, String var3, AsyncCallback<Task> var4, InvocationConfig var5);
}

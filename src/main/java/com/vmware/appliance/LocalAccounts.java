package com.vmware.appliance;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface LocalAccounts extends Service, LocalAccountsTypes {
   LocalAccountsTypes.Info get(String var1);

   LocalAccountsTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<LocalAccountsTypes.Info> var2);

   void get(String var1, AsyncCallback<LocalAccountsTypes.Info> var2, InvocationConfig var3);

   List<String> list();

   List<String> list(InvocationConfig var1);

   void list(AsyncCallback<List<String>> var1);

   void list(AsyncCallback<List<String>> var1, InvocationConfig var2);

   void create(String var1, LocalAccountsTypes.Config var2);

   void create(String var1, LocalAccountsTypes.Config var2, InvocationConfig var3);

   void create(String var1, LocalAccountsTypes.Config var2, AsyncCallback<Void> var3);

   void create(String var1, LocalAccountsTypes.Config var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void set(String var1, LocalAccountsTypes.Config var2);

   void set(String var1, LocalAccountsTypes.Config var2, InvocationConfig var3);

   void set(String var1, LocalAccountsTypes.Config var2, AsyncCallback<Void> var3);

   void set(String var1, LocalAccountsTypes.Config var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void update(String var1, LocalAccountsTypes.UpdateConfig var2);

   void update(String var1, LocalAccountsTypes.UpdateConfig var2, InvocationConfig var3);

   void update(String var1, LocalAccountsTypes.UpdateConfig var2, AsyncCallback<Void> var3);

   void update(String var1, LocalAccountsTypes.UpdateConfig var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void delete(String var1);

   void delete(String var1, InvocationConfig var2);

   void delete(String var1, AsyncCallback<Void> var2);

   void delete(String var1, AsyncCallback<Void> var2, InvocationConfig var3);
}

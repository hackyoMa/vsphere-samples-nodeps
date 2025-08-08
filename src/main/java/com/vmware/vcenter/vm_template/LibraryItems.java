package com.vmware.vcenter.vm_template;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface LibraryItems extends Service, LibraryItemsTypes {
   String create(LibraryItemsTypes.CreateSpec var1);

   String create(LibraryItemsTypes.CreateSpec var1, InvocationConfig var2);

   void create(LibraryItemsTypes.CreateSpec var1, AsyncCallback<String> var2);

   void create(LibraryItemsTypes.CreateSpec var1, AsyncCallback<String> var2, InvocationConfig var3);

   String deploy(String var1, LibraryItemsTypes.DeploySpec var2);

   String deploy(String var1, LibraryItemsTypes.DeploySpec var2, InvocationConfig var3);

   void deploy(String var1, LibraryItemsTypes.DeploySpec var2, AsyncCallback<String> var3);

   void deploy(String var1, LibraryItemsTypes.DeploySpec var2, AsyncCallback<String> var3, InvocationConfig var4);

   LibraryItemsTypes.Info get(String var1);

   LibraryItemsTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<LibraryItemsTypes.Info> var2);

   void get(String var1, AsyncCallback<LibraryItemsTypes.Info> var2, InvocationConfig var3);
}

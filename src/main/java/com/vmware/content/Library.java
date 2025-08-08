package com.vmware.content;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Library extends Service, LibraryTypes {
   LibraryModel get(String var1);

   LibraryModel get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<LibraryModel> var2);

   void get(String var1, AsyncCallback<LibraryModel> var2, InvocationConfig var3);

   List<String> list();

   List<String> list(InvocationConfig var1);

   void list(AsyncCallback<List<String>> var1);

   void list(AsyncCallback<List<String>> var1, InvocationConfig var2);

   List<String> find(LibraryTypes.FindSpec var1);

   List<String> find(LibraryTypes.FindSpec var1, InvocationConfig var2);

   void find(LibraryTypes.FindSpec var1, AsyncCallback<List<String>> var2);

   void find(LibraryTypes.FindSpec var1, AsyncCallback<List<String>> var2, InvocationConfig var3);

   void update(String var1, LibraryModel var2);

   void update(String var1, LibraryModel var2, InvocationConfig var3);

   void update(String var1, LibraryModel var2, AsyncCallback<Void> var3);

   void update(String var1, LibraryModel var2, AsyncCallback<Void> var3, InvocationConfig var4);
}

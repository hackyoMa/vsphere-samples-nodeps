package com.vmware.content;

import com.vmware.content.library.SubscriptionInfo;
import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface SubscribedLibrary extends Service, SubscribedLibraryTypes {
   String create(String var1, LibraryModel var2);

   String create(String var1, LibraryModel var2, InvocationConfig var3);

   void create(String var1, LibraryModel var2, AsyncCallback<String> var3);

   void create(String var1, LibraryModel var2, AsyncCallback<String> var3, InvocationConfig var4);

   void delete(String var1);

   void delete(String var1, InvocationConfig var2);

   void delete(String var1, AsyncCallback<Void> var2);

   void delete(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void evict(String var1);

   void evict(String var1, InvocationConfig var2);

   void evict(String var1, AsyncCallback<Void> var2);

   void evict(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   LibraryModel get(String var1);

   LibraryModel get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<LibraryModel> var2);

   void get(String var1, AsyncCallback<LibraryModel> var2, InvocationConfig var3);

   List<String> list();

   List<String> list(InvocationConfig var1);

   void list(AsyncCallback<List<String>> var1);

   void list(AsyncCallback<List<String>> var1, InvocationConfig var2);

   void sync(String var1);

   void sync(String var1, InvocationConfig var2);

   void sync(String var1, AsyncCallback<Void> var2);

   void sync(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void update(String var1, LibraryModel var2);

   void update(String var1, LibraryModel var2, InvocationConfig var3);

   void update(String var1, LibraryModel var2, AsyncCallback<Void> var3);

   void update(String var1, LibraryModel var2, AsyncCallback<Void> var3, InvocationConfig var4);

   SubscribedLibraryTypes.ProbeResult probe(SubscriptionInfo var1);

   SubscribedLibraryTypes.ProbeResult probe(SubscriptionInfo var1, InvocationConfig var2);

   void probe(SubscriptionInfo var1, AsyncCallback<SubscribedLibraryTypes.ProbeResult> var2);

   void probe(SubscriptionInfo var1, AsyncCallback<SubscribedLibraryTypes.ProbeResult> var2, InvocationConfig var3);
}

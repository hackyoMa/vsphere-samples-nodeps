package com.vmware.content.library;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface SubscribedItem extends Service, SubscribedItemTypes {
   void evict(String var1);

   void evict(String var1, InvocationConfig var2);

   void evict(String var1, AsyncCallback<Void> var2);

   void evict(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void sync(String var1, boolean var2);

   void sync(String var1, boolean var2, InvocationConfig var3);

   void sync(String var1, boolean var2, AsyncCallback<Void> var3);

   void sync(String var1, boolean var2, AsyncCallback<Void> var3, InvocationConfig var4);
}

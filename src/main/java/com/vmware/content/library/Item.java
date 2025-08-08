package com.vmware.content.library;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Item extends Service, ItemTypes {
   String copy(String var1, String var2, ItemModel var3);

   String copy(String var1, String var2, ItemModel var3, InvocationConfig var4);

   void copy(String var1, String var2, ItemModel var3, AsyncCallback<String> var4);

   void copy(String var1, String var2, ItemModel var3, AsyncCallback<String> var4, InvocationConfig var5);

   String create(String var1, ItemModel var2);

   String create(String var1, ItemModel var2, InvocationConfig var3);

   void create(String var1, ItemModel var2, AsyncCallback<String> var3);

   void create(String var1, ItemModel var2, AsyncCallback<String> var3, InvocationConfig var4);

   void delete(String var1);

   void delete(String var1, InvocationConfig var2);

   void delete(String var1, AsyncCallback<Void> var2);

   void delete(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   ItemModel get(String var1);

   ItemModel get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<ItemModel> var2);

   void get(String var1, AsyncCallback<ItemModel> var2, InvocationConfig var3);

   List<String> list(String var1);

   List<String> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<String>> var2);

   void list(String var1, AsyncCallback<List<String>> var2, InvocationConfig var3);

   List<String> find(ItemTypes.FindSpec var1);

   List<String> find(ItemTypes.FindSpec var1, InvocationConfig var2);

   void find(ItemTypes.FindSpec var1, AsyncCallback<List<String>> var2);

   void find(ItemTypes.FindSpec var1, AsyncCallback<List<String>> var2, InvocationConfig var3);

   void update(String var1, ItemModel var2);

   void update(String var1, ItemModel var2, InvocationConfig var3);

   void update(String var1, ItemModel var2, AsyncCallback<Void> var3);

   void update(String var1, ItemModel var2, AsyncCallback<Void> var3, InvocationConfig var4);
}

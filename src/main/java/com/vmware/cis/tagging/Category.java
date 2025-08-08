package com.vmware.cis.tagging;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Category extends Service, CategoryTypes {
   String create(CategoryTypes.CreateSpec var1);

   String create(CategoryTypes.CreateSpec var1, InvocationConfig var2);

   void create(CategoryTypes.CreateSpec var1, AsyncCallback<String> var2);

   void create(CategoryTypes.CreateSpec var1, AsyncCallback<String> var2, InvocationConfig var3);

   CategoryModel get(String var1);

   CategoryModel get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<CategoryModel> var2);

   void get(String var1, AsyncCallback<CategoryModel> var2, InvocationConfig var3);

   void update(String var1, CategoryTypes.UpdateSpec var2);

   void update(String var1, CategoryTypes.UpdateSpec var2, InvocationConfig var3);

   void update(String var1, CategoryTypes.UpdateSpec var2, AsyncCallback<Void> var3);

   void update(String var1, CategoryTypes.UpdateSpec var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void delete(String var1);

   void delete(String var1, InvocationConfig var2);

   void delete(String var1, AsyncCallback<Void> var2);

   void delete(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   List<String> list();

   List<String> list(InvocationConfig var1);

   void list(AsyncCallback<List<String>> var1);

   void list(AsyncCallback<List<String>> var1, InvocationConfig var2);

   List<String> listUsedCategories(String var1);

   List<String> listUsedCategories(String var1, InvocationConfig var2);

   void listUsedCategories(String var1, AsyncCallback<List<String>> var2);

   void listUsedCategories(String var1, AsyncCallback<List<String>> var2, InvocationConfig var3);

   void addToUsedBy(String var1, String var2);

   void addToUsedBy(String var1, String var2, InvocationConfig var3);

   void addToUsedBy(String var1, String var2, AsyncCallback<Void> var3);

   void addToUsedBy(String var1, String var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void removeFromUsedBy(String var1, String var2);

   void removeFromUsedBy(String var1, String var2, InvocationConfig var3);

   void removeFromUsedBy(String var1, String var2, AsyncCallback<Void> var3);

   void removeFromUsedBy(String var1, String var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void revokePropagatingPermissions(String var1);

   void revokePropagatingPermissions(String var1, InvocationConfig var2);

   void revokePropagatingPermissions(String var1, AsyncCallback<Void> var2);

   void revokePropagatingPermissions(String var1, AsyncCallback<Void> var2, InvocationConfig var3);
}

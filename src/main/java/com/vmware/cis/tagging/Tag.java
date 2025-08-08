package com.vmware.cis.tagging;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Tag extends Service, TagTypes {
   String create(TagTypes.CreateSpec var1);

   String create(TagTypes.CreateSpec var1, InvocationConfig var2);

   void create(TagTypes.CreateSpec var1, AsyncCallback<String> var2);

   void create(TagTypes.CreateSpec var1, AsyncCallback<String> var2, InvocationConfig var3);

   TagModel get(String var1);

   TagModel get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<TagModel> var2);

   void get(String var1, AsyncCallback<TagModel> var2, InvocationConfig var3);

   void update(String var1, TagTypes.UpdateSpec var2);

   void update(String var1, TagTypes.UpdateSpec var2, InvocationConfig var3);

   void update(String var1, TagTypes.UpdateSpec var2, AsyncCallback<Void> var3);

   void update(String var1, TagTypes.UpdateSpec var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void delete(String var1);

   void delete(String var1, InvocationConfig var2);

   void delete(String var1, AsyncCallback<Void> var2);

   void delete(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   List<String> list();

   List<String> list(InvocationConfig var1);

   void list(AsyncCallback<List<String>> var1);

   void list(AsyncCallback<List<String>> var1, InvocationConfig var2);

   List<String> listUsedTags(String var1);

   List<String> listUsedTags(String var1, InvocationConfig var2);

   void listUsedTags(String var1, AsyncCallback<List<String>> var2);

   void listUsedTags(String var1, AsyncCallback<List<String>> var2, InvocationConfig var3);

   List<String> listTagsForCategory(String var1);

   List<String> listTagsForCategory(String var1, InvocationConfig var2);

   void listTagsForCategory(String var1, AsyncCallback<List<String>> var2);

   void listTagsForCategory(String var1, AsyncCallback<List<String>> var2, InvocationConfig var3);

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

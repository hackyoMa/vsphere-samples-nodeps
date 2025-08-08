package com.vmware.content.library.item;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface UpdateSession extends Service, UpdateSessionTypes {
   String create(String var1, UpdateSessionModel var2);

   String create(String var1, UpdateSessionModel var2, InvocationConfig var3);

   void create(String var1, UpdateSessionModel var2, AsyncCallback<String> var3);

   void create(String var1, UpdateSessionModel var2, AsyncCallback<String> var3, InvocationConfig var4);

   UpdateSessionModel get(String var1);

   UpdateSessionModel get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<UpdateSessionModel> var2);

   void get(String var1, AsyncCallback<UpdateSessionModel> var2, InvocationConfig var3);

   List<String> list(String var1);

   List<String> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<String>> var2);

   void list(String var1, AsyncCallback<List<String>> var2, InvocationConfig var3);

   void complete(String var1);

   void complete(String var1, InvocationConfig var2);

   void complete(String var1, AsyncCallback<Void> var2);

   void complete(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void keepAlive(String var1, Long var2);

   void keepAlive(String var1, Long var2, InvocationConfig var3);

   void keepAlive(String var1, Long var2, AsyncCallback<Void> var3);

   void keepAlive(String var1, Long var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void cancel(String var1);

   void cancel(String var1, InvocationConfig var2);

   void cancel(String var1, AsyncCallback<Void> var2);

   void cancel(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void fail(String var1, String var2);

   void fail(String var1, String var2, InvocationConfig var3);

   void fail(String var1, String var2, AsyncCallback<Void> var3);

   void fail(String var1, String var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void delete(String var1);

   void delete(String var1, InvocationConfig var2);

   void delete(String var1, AsyncCallback<Void> var2);

   void delete(String var1, AsyncCallback<Void> var2, InvocationConfig var3);
}

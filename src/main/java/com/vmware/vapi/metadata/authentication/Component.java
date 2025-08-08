package com.vmware.vapi.metadata.authentication;

import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Component extends com.vmware.vapi.bindings.Service, ComponentTypes {
   List<String> list();

   List<String> list(InvocationConfig var1);

   void list(AsyncCallback<List<String>> var1);

   void list(AsyncCallback<List<String>> var1, InvocationConfig var2);

   ComponentData get(String var1);

   ComponentData get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<ComponentData> var2);

   void get(String var1, AsyncCallback<ComponentData> var2, InvocationConfig var3);

   String fingerprint(String var1);

   String fingerprint(String var1, InvocationConfig var2);

   void fingerprint(String var1, AsyncCallback<String> var2);

   void fingerprint(String var1, AsyncCallback<String> var2, InvocationConfig var3);
}

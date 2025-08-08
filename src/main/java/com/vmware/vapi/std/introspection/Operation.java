package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Set;

public interface Operation extends com.vmware.vapi.bindings.Service, OperationTypes {
   Set<String> list(String var1);

   Set<String> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<Set<String>> var2);

   void list(String var1, AsyncCallback<Set<String>> var2, InvocationConfig var3);

   OperationTypes.Info get(String var1, String var2);

   OperationTypes.Info get(String var1, String var2, InvocationConfig var3);

   void get(String var1, String var2, AsyncCallback<OperationTypes.Info> var3);

   void get(String var1, String var2, AsyncCallback<OperationTypes.Info> var3, InvocationConfig var4);
}

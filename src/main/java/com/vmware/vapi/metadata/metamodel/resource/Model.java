package com.vmware.vapi.metadata.metamodel.resource;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Set;

public interface Model extends Service, ModelTypes {
   Set<String> list(String var1);

   Set<String> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<Set<String>> var2);

   void list(String var1, AsyncCallback<Set<String>> var2, InvocationConfig var3);
}

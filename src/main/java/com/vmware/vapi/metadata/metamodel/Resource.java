package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Set;

public interface Resource extends com.vmware.vapi.bindings.Service, ResourceTypes {
   Set<String> list();

   Set<String> list(InvocationConfig var1);

   void list(AsyncCallback<Set<String>> var1);

   void list(AsyncCallback<Set<String>> var1, InvocationConfig var2);
}

package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Structure extends com.vmware.vapi.bindings.Service, StructureTypes {
   List<String> list();

   List<String> list(InvocationConfig var1);

   void list(AsyncCallback<List<String>> var1);

   void list(AsyncCallback<List<String>> var1, InvocationConfig var2);

   StructureInfo get(String var1);

   StructureInfo get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<StructureInfo> var2);

   void get(String var1, AsyncCallback<StructureInfo> var2, InvocationConfig var3);
}

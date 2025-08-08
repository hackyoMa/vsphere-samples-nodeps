package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Enumeration extends com.vmware.vapi.bindings.Service, EnumerationTypes {
   List<String> list();

   List<String> list(InvocationConfig var1);

   void list(AsyncCallback<List<String>> var1);

   void list(AsyncCallback<List<String>> var1, InvocationConfig var2);

   EnumerationInfo get(String var1);

   EnumerationInfo get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<EnumerationInfo> var2);

   void get(String var1, AsyncCallback<EnumerationInfo> var2, InvocationConfig var3);
}

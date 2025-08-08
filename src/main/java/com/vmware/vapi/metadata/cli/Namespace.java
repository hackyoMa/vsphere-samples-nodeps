package com.vmware.vapi.metadata.cli;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Namespace extends Service, NamespaceTypes {
   List<NamespaceTypes.Identity> list();

   List<NamespaceTypes.Identity> list(InvocationConfig var1);

   void list(AsyncCallback<List<NamespaceTypes.Identity>> var1);

   void list(AsyncCallback<List<NamespaceTypes.Identity>> var1, InvocationConfig var2);

   NamespaceTypes.Info get(NamespaceTypes.Identity var1);

   NamespaceTypes.Info get(NamespaceTypes.Identity var1, InvocationConfig var2);

   void get(NamespaceTypes.Identity var1, AsyncCallback<NamespaceTypes.Info> var2);

   void get(NamespaceTypes.Identity var1, AsyncCallback<NamespaceTypes.Info> var2, InvocationConfig var3);

   String fingerprint();

   String fingerprint(InvocationConfig var1);

   void fingerprint(AsyncCallback<String> var1);

   void fingerprint(AsyncCallback<String> var1, InvocationConfig var2);
}

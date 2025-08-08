package com.vmware.vmc.orgs;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface AccountLink extends Service, AccountLinkTypes {
   void create(String var1);

   void create(String var1, InvocationConfig var2);

   void create(String var1, AsyncCallback<Void> var2);

   void create(String var1, AsyncCallback<Void> var2, InvocationConfig var3);
}

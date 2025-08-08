package com.vmware.vapi.std.activation;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface ActivationManager extends Service, ActivationManagerTypes {
   void cancel(String var1);

   void cancel(String var1, InvocationConfig var2);

   void cancel(String var1, AsyncCallback<Void> var2);

   void cancel(String var1, AsyncCallback<Void> var2, InvocationConfig var3);
}

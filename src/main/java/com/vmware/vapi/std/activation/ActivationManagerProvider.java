package com.vmware.vapi.std.activation;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.server.AsyncContext;

public interface ActivationManagerProvider extends Service, ActivationManagerTypes {
   void cancel(String var1, AsyncContext<Void> var2);
}

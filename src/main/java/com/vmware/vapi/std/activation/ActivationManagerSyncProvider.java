package com.vmware.vapi.std.activation;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.server.InvocationContext;

public interface ActivationManagerSyncProvider extends Service, ActivationManagerTypes {
   void cancel(String var1, InvocationContext var2);
}

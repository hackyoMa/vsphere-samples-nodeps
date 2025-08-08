package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.server.InvocationContext;
import java.util.Set;

public interface OperationSyncProvider extends com.vmware.vapi.bindings.Service, OperationTypes {
   Set<String> list(String var1, InvocationContext var2);

   OperationTypes.Info get(String var1, String var2, InvocationContext var3);
}

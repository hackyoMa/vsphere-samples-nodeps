package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.server.AsyncContext;
import java.util.Set;

public interface OperationProvider extends com.vmware.vapi.bindings.Service, OperationTypes {
   void list(String var1, AsyncContext<Set<String>> var2);

   void get(String var1, String var2, AsyncContext<OperationTypes.Info> var3);
}

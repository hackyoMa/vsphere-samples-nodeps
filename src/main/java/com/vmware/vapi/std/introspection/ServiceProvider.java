package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.server.AsyncContext;
import java.util.Set;

public interface ServiceProvider extends com.vmware.vapi.bindings.Service, ServiceTypes {
   void list(AsyncContext<Set<String>> var1);

   void get(String var1, AsyncContext<ServiceTypes.Info> var2);
}

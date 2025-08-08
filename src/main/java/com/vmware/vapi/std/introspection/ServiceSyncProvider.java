package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.server.InvocationContext;
import java.util.Set;

public interface ServiceSyncProvider extends com.vmware.vapi.bindings.Service, ServiceTypes {
   Set<String> list(InvocationContext var1);

   ServiceTypes.Info get(String var1, InvocationContext var2);
}

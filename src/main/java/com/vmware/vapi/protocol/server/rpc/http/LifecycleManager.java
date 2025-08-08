package com.vmware.vapi.protocol.server.rpc.http;

import java.util.List;

public interface LifecycleManager extends LifecycleListener {
   void addLifecycleListener(LifecycleListener var1);

   void setLifecycleListeners(List<LifecycleListener> var1);
}

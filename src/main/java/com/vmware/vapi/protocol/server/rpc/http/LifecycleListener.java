package com.vmware.vapi.protocol.server.rpc.http;

public interface LifecycleListener {
   void shutdown();

   void shutdownNow();
}

package com.vmware.vapi.server;

import com.vmware.vapi.protocol.ProtocolConnection;

public interface ServerInterface extends Runnable {
   void stop();

   boolean waitForShutdown(long var1) throws InterruptedException;

   void run();

   ProtocolConnection getLocalConnection();
}

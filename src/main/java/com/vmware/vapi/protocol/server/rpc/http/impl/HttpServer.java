package com.vmware.vapi.protocol.server.rpc.http.impl;

import com.vmware.vapi.protocol.ProtocolHandler;
import com.vmware.vapi.protocol.server.rpc.http.Server;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class HttpServer implements ProtocolHandler {
   private static final Logger logger = LoggerFactory.getLogger(HttpServer.class);
   private final Server server;

   public HttpServer(Server server) {
      this.server = server;
   }

   public void start() {
      try {
         this.server.start();
      } catch (Exception var2) {
         logger.error((String)"Caught exception during start of Http server", (Throwable)var2);
      }

   }

   public void stop() {
      logger.debug("Stopping HttpServer");

      try {
         this.server.stop();
      } catch (Exception var2) {
         logger.error((String)"Caught exception while trying to stop Http server", (Throwable)var2);
      }

   }
}

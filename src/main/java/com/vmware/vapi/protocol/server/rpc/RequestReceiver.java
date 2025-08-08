package com.vmware.vapi.protocol.server.rpc;

import java.io.IOException;
import java.io.InputStream;

public interface RequestReceiver {
   void requestReceived(InputStream var1, RequestReceiver.TransportContext var2) throws IOException;

   public interface RequestContext {
      String getUserAgent();
   }

   public interface TransportContext {
      void send(InputStream var1, int var2, boolean var3) throws IOException;

      RequestReceiver.RequestContext getRequestContext();
   }
}

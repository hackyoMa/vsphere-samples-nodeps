package com.vmware.vapi.internal.protocol.client.rpc;

import com.vmware.vapi.internal.core.abort.AbortHandle;
import java.io.InputStream;

public interface CorrelatingClient {
   void send(InputStream var1, int var2, AbortHandle var3, CorrelatingClient.ResponseCallback var4);

   void close();

   public interface ResponseCallback {
      void failed(RuntimeException var1);

      void received(InputStream var1);
   }
}

package com.vmware.vapi.protocol.local;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.protocol.ProtocolHandler;

public final class LocalProtocol implements ProtocolHandler {
   private final ApiProvider provider;

   public LocalProtocol(ApiProvider provider) {
      this.provider = provider;
   }

   public void start() {
   }

   public void stop() {
   }

   public ApiProvider getApiProvider() {
      return this.provider;
   }
}

package com.vmware.vapi.protocol.local;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.ApiProviderStub;
import com.vmware.vapi.core.ApiProviderStubImpl;
import com.vmware.vapi.protocol.ProtocolConnection;

public class LocalConnection implements ProtocolConnection {
   private LocalProtocol localProtocol;

   public LocalConnection(LocalProtocol localProtocol) {
      if (localProtocol == null) {
         throw new IllegalArgumentException("Local protocol is required.");
      } else {
         this.localProtocol = localProtocol;
      }
   }

   public void disconnect() {
   }

   public ApiProvider getApiProvider() {
      return this.localProtocol.getApiProvider();
   }

   public ApiProviderStub getApiProviderStub() {
      return new ApiProviderStubImpl(this.getApiProvider());
   }
}

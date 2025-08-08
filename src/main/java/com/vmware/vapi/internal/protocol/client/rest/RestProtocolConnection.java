package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.ApiProviderStub;
import com.vmware.vapi.protocol.ProtocolConnection;

public class RestProtocolConnection implements ProtocolConnection {
   private ApiProvider restApiProvider;

   public RestProtocolConnection(ApiProvider apiProvider) {
      this.restApiProvider = apiProvider;
   }

   public void disconnect() {
   }

   public ApiProvider getApiProvider() {
      return this.restApiProvider;
   }

   public ApiProviderStub getApiProviderStub() {
      return null;
   }
}

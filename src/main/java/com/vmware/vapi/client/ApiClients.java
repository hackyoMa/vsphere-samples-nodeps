package com.vmware.vapi.client;

import com.vmware.vapi.internal.client.ApiClientImpl;
import com.vmware.vapi.internal.protocol.RestProtocol;

public class ApiClients {
   public static ApiClient newRestClient(String baseUrl) {
      return new ApiClientImpl(baseUrl, RestProtocol.getInstance(), Configuration.newEmptyConfig());
   }

   public static ApiClient newRestClient(String baseUrl, Configuration config) {
      return new ApiClientImpl(baseUrl, RestProtocol.getInstance(), config);
   }
}

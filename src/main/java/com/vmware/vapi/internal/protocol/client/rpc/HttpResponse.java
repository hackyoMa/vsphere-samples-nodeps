package com.vmware.vapi.internal.protocol.client.rpc;

import java.util.List;
import java.util.Map;

public interface HttpResponse {
   int getStatusCode();

   Map<String, List<String>> getHeaders();

   byte[] getBody();
}

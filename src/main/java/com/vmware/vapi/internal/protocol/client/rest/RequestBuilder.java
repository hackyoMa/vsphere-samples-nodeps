package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.protocol.client.rpc.HttpRequest;
import java.util.List;
import java.util.Map;

public interface RequestBuilder {
   String buildUrl(StructValue var1);

   HttpRequest.HttpMethod getMethod();

   Map<String, List<String>> buildHeaders(StructValue var1);

   byte[] buildBody(StructValue var1);
}

package com.vmware.vapi.internal.protocol.client.rest.authn;

import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.internal.protocol.client.rpc.HttpRequest;

public interface HttpRequestAuthorizer {
   void authorize(HttpRequest var1, ExecutionContext.SecurityContext var2);
}

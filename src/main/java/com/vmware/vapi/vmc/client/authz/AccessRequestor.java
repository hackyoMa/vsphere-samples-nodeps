package com.vmware.vapi.vmc.client.authz;

import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.internal.protocol.client.rpc.RestTransport;

public interface AccessRequestor {
   void requestAccess(RestTransport var1, ExecutionContext.SecurityContext var2, AuthorizationResponseHandler var3);
}

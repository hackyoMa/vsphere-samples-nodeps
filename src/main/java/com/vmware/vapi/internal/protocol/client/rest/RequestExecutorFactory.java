package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.internal.protocol.client.rpc.RestTransport;

public interface RequestExecutorFactory {
   RequestExecutor createRequestExecutor(RestTransport var1, ResponseParser var2);
}

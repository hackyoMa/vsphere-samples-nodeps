package com.vmware.vapi.protocol.server.rpc.http;

import com.vmware.vapi.protocol.server.rpc.RequestReceiver;

public interface MediaTypeResolver {
   RequestReceiver getHandler(String var1);
}

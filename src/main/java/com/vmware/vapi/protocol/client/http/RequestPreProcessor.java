package com.vmware.vapi.protocol.client.http;

import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.internal.protocol.client.rpc.HttpRequest;

public interface RequestPreProcessor {
   HttpRequest handle(String var1, String var2, HttpRequest var3, DataValue var4, ExecutionContext var5);
}

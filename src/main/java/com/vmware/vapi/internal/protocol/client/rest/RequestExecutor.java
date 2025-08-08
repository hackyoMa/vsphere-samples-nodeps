package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.internal.protocol.client.rpc.HttpRequest;

public interface RequestExecutor {
   void execute(String var1, String var2, HttpRequest var3, ExecutionContext var4, AsyncHandle<MethodResult> var5);
}

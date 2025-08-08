package com.vmware.vapi.protocol.client.http;

import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.internal.protocol.client.rpc.HttpResponse;

public interface ResponsePostProcessor {
   MethodResult handle(String var1, String var2, MethodResult var3, HttpResponse var4);
}

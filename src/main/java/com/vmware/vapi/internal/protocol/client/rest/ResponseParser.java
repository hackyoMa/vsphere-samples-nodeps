package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.internal.protocol.client.rpc.HttpResponse;

public interface ResponseParser {
   MethodResult parse(String var1, String var2, HttpResponse var3);
}

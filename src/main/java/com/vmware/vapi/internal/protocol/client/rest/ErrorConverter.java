package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.internal.protocol.client.rpc.HttpResponse;

public interface ErrorConverter {
   ErrorValue getError(HttpResponse var1);
}

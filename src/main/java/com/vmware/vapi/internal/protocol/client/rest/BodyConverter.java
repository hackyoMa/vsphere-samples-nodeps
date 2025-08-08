package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.internal.protocol.client.rpc.HttpResponse;

public interface BodyConverter {
   DataValue getResult(String var1, String var2, HttpResponse var3);
}

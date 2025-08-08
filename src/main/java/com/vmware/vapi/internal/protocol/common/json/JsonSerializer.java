package com.vmware.vapi.internal.protocol.common.json;

import com.vmware.vapi.protocol.common.json.JsonRpcSerializer;

public interface JsonSerializer extends JsonRpcSerializer {
   byte[] serialize(Object var1);
}

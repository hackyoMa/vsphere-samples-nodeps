package com.vmware.vapi.internal.protocol.common.json;

import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.data.DataValue;

public interface JsonInvokeParams {
   ExecutionContext getCtx();

   DataValue getInput();
}

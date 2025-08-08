package com.vmware.vapi.bindings.server;

import com.vmware.vapi.core.ExecutionContext;

public interface InvocationContext {
   ExecutionContext getExecutionContext();

   boolean isTask();
}

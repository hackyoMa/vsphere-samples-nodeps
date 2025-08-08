package com.vmware.vapi.bindings.client;

import com.vmware.vapi.core.ExecutionContext;

public final class InvocationConfig {
   private final ExecutionContext executionContext;

   public InvocationConfig(ExecutionContext executionContext) {
      this.executionContext = executionContext;
   }

   public ExecutionContext getExecutionContext() {
      return this.executionContext;
   }
}

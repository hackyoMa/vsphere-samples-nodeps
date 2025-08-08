package com.vmware.vapi.bindings.server.impl;

import com.vmware.vapi.bindings.server.InvocationContext;
import com.vmware.vapi.core.ExecutionContext;
import org.apache.commons.lang.Validate;

public final class InvocationContextImpl implements InvocationContext {
   private final ExecutionContext executionContext;
   private final boolean isTask;

   public InvocationContextImpl(ExecutionContext executionContext) {
      this(executionContext, false);
   }

   public InvocationContextImpl(ExecutionContext executionContext, boolean isTask) {
      Validate.notNull(executionContext);
      this.executionContext = executionContext;
      this.isTask = isTask;
   }

   public ExecutionContext getExecutionContext() {
      return this.executionContext;
   }

   public boolean isTask() {
      return this.isTask;
   }
}

package com.vmware.vapi.bindings.server;

import com.vmware.vapi.std.Progress;

public abstract class AsyncContext<T> {
   public abstract InvocationContext getInvocationContext();

   public abstract void updateProgress(Progress var1);

   public abstract void setResult(T var1);

   public abstract void setError(RuntimeException var1);
}

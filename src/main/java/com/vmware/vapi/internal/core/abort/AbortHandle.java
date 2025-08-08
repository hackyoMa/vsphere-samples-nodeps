package com.vmware.vapi.internal.core.abort;

public interface AbortHandle {
   void addAbortListener(AbortListener var1);

   void abort();

   boolean isAborted();
}

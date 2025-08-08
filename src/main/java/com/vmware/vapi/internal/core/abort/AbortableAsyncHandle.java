package com.vmware.vapi.internal.core.abort;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.util.async.DecoratorAsyncHandle;
import org.apache.commons.lang.Validate;

public class AbortableAsyncHandle<T> extends DecoratorAsyncHandle<T> implements AbortHandleProvider {
   private final AbortHandle abortHandle;

   public AbortableAsyncHandle(AsyncHandle<T> decorated, AbortHandle handle) {
      super(decorated);
      Validate.notNull(handle);
      this.abortHandle = handle;
   }

   public AbortHandle getAbortHandle() {
      return this.abortHandle;
   }
}

package com.vmware.vapi.internal.util.async;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.util.async.DecoratorAsyncHandle;

public abstract class FilterAsyncHandle<T> extends DecoratorAsyncHandle<T> {
   public FilterAsyncHandle(AsyncHandle<T> asyncHandle) {
      super(asyncHandle);
   }

   protected abstract T filterResult(T var1);

   public void setResult(T result) {
      RuntimeException error = null;
      T newResult = null;

      try {
         newResult = this.filterResult(result);
      } catch (RuntimeException var5) {
         error = var5;
      }

      if (error == null) {
         this.decorated.setResult(newResult);
      } else {
         this.decorated.setError(error);
      }

   }
}

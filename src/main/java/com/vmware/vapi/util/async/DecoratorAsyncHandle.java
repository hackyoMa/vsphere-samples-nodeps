package com.vmware.vapi.util.async;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.data.DataValue;
import org.apache.commons.lang.Validate;

public class DecoratorAsyncHandle<T> extends AsyncHandle<T> {
   protected final AsyncHandle<T> decorated;

   public DecoratorAsyncHandle(AsyncHandle<T> decorated) {
      Validate.notNull(decorated);
      this.decorated = decorated;
   }

   public void updateProgress(DataValue progress) {
      this.decorated.updateProgress(progress);
   }

   public void setResult(T result) {
      this.decorated.setResult(result);
   }

   public void setError(RuntimeException error) {
      this.decorated.setError(error);
   }
}

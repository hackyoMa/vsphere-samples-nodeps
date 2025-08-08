package com.vmware.vapi.internal.provider.introspection;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ErrorValueException;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.DataValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

abstract class IntrospectionAsyncHandle<T> extends AsyncHandle<T> {
   private static final Logger logger = LoggerFactory.getLogger(IntrospectionAsyncHandle.class);
   private final AsyncHandle<MethodResult> resultHandle;

   public IntrospectionAsyncHandle(AsyncHandle<MethodResult> resultHandle) {
      this.resultHandle = resultHandle;
   }

   protected abstract DataValue convert(T var1);

   public void updateProgress(DataValue progress) {
      this.resultHandle.updateProgress(progress);
   }

   public void setResult(T result) {
      DataValue converted;
      try {
         converted = this.convert(result);
      } catch (ErrorValueException var4) {
         this.resultHandle.setResult(MethodResult.newErrorResult(var4.getErrorValue()));
         return;
      } catch (RuntimeException var5) {
         logger.error((String)"Could not serialize the result of an introspection operation", (Throwable)var5);
         this.resultHandle.setError(var5);
         return;
      }

      if (converted != null) {
         this.resultHandle.setResult(MethodResult.newResult(converted));
      }
   }

   public void setError(RuntimeException error) {
      if (error instanceof ErrorValueException) {
         ErrorValueException ex = (ErrorValueException)error;
         this.resultHandle.setResult(MethodResult.newErrorResult(ex.getErrorValue()));
      } else {
         this.resultHandle.setError(error);
      }

   }
}

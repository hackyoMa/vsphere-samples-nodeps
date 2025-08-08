package com.vmware.vapi.internal.util.async;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.data.DataValue;
import org.apache.commons.lang.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class StrictAsyncHandle<T> extends AsyncHandle<T> {
   private static final Logger logger = LoggerFactory.getLogger(StrictAsyncHandle.class);
   private final AsyncHandle<T> decorated;
   private Object lock = new Object();
   private boolean completed = false;
   private StackTraceElement[] completedAt;

   public StrictAsyncHandle(AsyncHandle<T> decorated) {
      this.decorated = decorated;
   }

   public void updateProgress(DataValue progress) {
      synchronized(this.lock) {
         this.assertNotCompleted();
         this.decorated.updateProgress(progress);
      }
   }

   public void setResult(T result) {
      synchronized(this.lock) {
         this.assertNotCompleted();
         this.decorated.setResult(result);
         this.markCompleted();
      }
   }

   public void setError(RuntimeException error) {
      synchronized(this.lock) {
         this.assertNotCompleted();
         this.decorated.setError(error);
         this.markCompleted();
      }
   }

   private void markCompleted() {
      this.completed = true;
      this.completedAt = Thread.currentThread().getStackTrace();
   }

   private void assertNotCompleted() {
      if (this.completed) {
         if (logger.isErrorEnabled()) {
            String currentStackTrace = ExceptionUtils.getStackTrace(new Throwable());
            Throwable prevTrace = new Throwable();
            prevTrace.setStackTrace(this.completedAt);
            String prevStrackTrace = ExceptionUtils.getStackTrace(prevTrace);
            String newLine = System.getProperty("line.separator");
            logger.error("Second attempt to complete the request" + newLine + currentStackTrace + newLine + "First attempt to complete the request" + newLine + prevStrackTrace);
         }

         throw new IllegalStateException("Operation is already completed");
      }
   }
}

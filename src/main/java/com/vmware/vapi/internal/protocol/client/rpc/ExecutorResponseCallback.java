package com.vmware.vapi.internal.protocol.client.rpc;

import java.io.InputStream;
import java.util.concurrent.Executor;
import org.apache.commons.lang.Validate;

public final class ExecutorResponseCallback implements CorrelatingClient.ResponseCallback {
   private final CorrelatingClient.ResponseCallback cb;
   private final Executor executor;

   public ExecutorResponseCallback(CorrelatingClient.ResponseCallback cb, Executor executor) {
      Validate.notNull(cb);
      Validate.notNull(executor);
      this.cb = cb;
      this.executor = executor;
   }

   public void received(final InputStream response) {
      Runnable task = new Runnable() {
         public void run() {
            try {
               ExecutorResponseCallback.this.cb.received(response);
            } catch (RuntimeException var2) {
               ExecutorResponseCallback.this.cb.failed(var2);
            }

         }
      };
      this.executor.execute(task);
   }

   public void failed(final RuntimeException error) {
      Runnable task = new Runnable() {
         public void run() {
            ExecutorResponseCallback.this.cb.failed(error);
         }
      };
      this.executor.execute(task);
   }
}

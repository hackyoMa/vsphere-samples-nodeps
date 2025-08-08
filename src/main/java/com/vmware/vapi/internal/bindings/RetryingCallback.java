package com.vmware.vapi.internal.bindings;

import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.RetryPolicy;
import com.vmware.vapi.std.Progress;
import org.apache.commons.lang.Validate;

public final class RetryingCallback<T> extends AsyncCallback<T> {
   private final AsyncCallback<T> decoratedCallback;
   private final RetryPolicy retryPolicy;
   private final RetryPolicy.RetryContext retryContext;
   private final int invocationAttempt;
   private final RetryingCallback.Retryable retryable;

   public RetryingCallback(AsyncCallback<T> decoratedCallback, RetryPolicy retryPolicy, RetryPolicy.RetryContext retryContext, int invocationAttempt, RetryingCallback.Retryable retryable) {
      Validate.notNull(decoratedCallback);
      Validate.notNull(retryPolicy);
      Validate.notNull(retryContext);
      Validate.isTrue(invocationAttempt >= 0);
      Validate.notNull(retryable);
      this.decoratedCallback = decoratedCallback;
      this.retryPolicy = retryPolicy;
      this.retryContext = retryContext;
      this.invocationAttempt = invocationAttempt;
      this.retryable = retryable;
   }

   public void onProgress(Progress progress) {
      this.decoratedCallback.onProgress(progress);
   }

   public void onResult(T result) {
      this.decoratedCallback.onResult(result);
   }

   public void onError(RuntimeException error) {
      RetryPolicy.RetrySpec retrySpec = this.retryPolicy.onInvocationError(error, this.retryContext, this.invocationAttempt);
      if (retrySpec == null) {
         this.decoratedCallback.onError(error);
      } else {
         this.retryable.retry(retrySpec);
      }

   }

   public interface Retryable {
      void retry(RetryPolicy.RetrySpec var1);
   }
}

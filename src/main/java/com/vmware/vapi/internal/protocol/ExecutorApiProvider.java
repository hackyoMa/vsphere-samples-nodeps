package com.vmware.vapi.internal.protocol;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.DecoratorApiProvider;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.DataValue;
import java.util.concurrent.Executor;
import org.apache.commons.lang.Validate;

public final class ExecutorApiProvider extends DecoratorApiProvider {
   private final Executor executor;

   public ExecutorApiProvider(ApiProvider apiProvider, Executor executor) {
      super(apiProvider);
      Validate.notNull(executor);
      this.executor = executor;
   }

   public void invoke(final String serviceId, final String operationId, final DataValue input, final ExecutionContext ctx, final AsyncHandle<MethodResult> asyncHandle) {
      Runnable task = new Runnable() {
         public void run() {
            try {
               ExecutorApiProvider.this.decoratedProvider.invoke(serviceId, operationId, input, ctx, asyncHandle);
            } catch (RuntimeException var2) {
               asyncHandle.setError(var2);
            }

         }
      };
      this.executor.execute(task);
   }
}

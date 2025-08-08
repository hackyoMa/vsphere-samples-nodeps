package com.vmware.vapi.core;

import com.vmware.vapi.data.DataValue;
import org.apache.commons.lang.Validate;

public abstract class DecoratorApiProvider implements ApiProvider {
   protected final ApiProvider decoratedProvider;

   public DecoratorApiProvider(ApiProvider decoratedProvider) {
      Validate.notNull(decoratedProvider);
      this.decoratedProvider = decoratedProvider;
   }

   public void invoke(String serviceId, String operationId, DataValue input, ExecutionContext ctx, AsyncHandle<MethodResult> asyncHandle) {
      this.decoratedProvider.invoke(serviceId, operationId, input, ctx, asyncHandle);
   }
}

package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.server.InvocationContext;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.ApiInterfaceSkeleton;
import com.vmware.vapi.internal.bindings.ApiMethodSkeleton;
import java.util.Collection;
import org.apache.commons.lang.Validate;

public class ProviderSyncApiInterface extends ApiInterfaceSkeleton {
   private ProviderSyncProvider impl;

   public ProviderSyncApiInterface() {
      this((Class)null);
   }

   public ProviderSyncApiInterface(Class<? extends ProviderSyncProvider> implClass) {
      this((ProviderSyncProvider)createImplInstance(implClass, "com.vmware.vapi.std.introspection.impl.ProviderImpl", ProviderSyncProvider.class));
   }

   public ProviderSyncApiInterface(ProviderSyncProvider impl) {
      super("com.vmware.vapi.std.introspection.provider");
      Validate.notNull(impl);
      this.impl = impl;
      this.registerMethod(new ProviderSyncApiInterface.GetApiMethod());
   }

   private class GetApiMethod extends ApiMethodSkeleton {
      public GetApiMethod() {
         super(ProviderSyncApiInterface.this.getIdentifier(), "get", ProviderDefinitions.__getInput, ProviderDefinitions.__getOutput, ProviderSyncApiInterface.this.getTypeConverter(), (Collection)null, MethodDefinition.TaskSupport.NONE);
      }

      public void doInvoke(InvocationContext invocationContext, StructValue inStruct, AsyncHandle<MethodResult> asyncHandle) {
         try {
            asyncHandle.setResult(MethodResult.newResult(ProviderSyncApiInterface.this.getTypeConverter().convertToVapi(ProviderSyncApiInterface.this.impl.get(invocationContext), ProviderDefinitions.__getOutput)));
         } catch (RuntimeException var5) {
            asyncHandle.setResult(MethodResult.newErrorResult(this.toErrorValue(var5)));
         }

      }
   }
}

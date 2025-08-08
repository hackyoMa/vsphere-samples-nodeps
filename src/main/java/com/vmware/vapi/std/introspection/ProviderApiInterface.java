package com.vmware.vapi.std.introspection;

import com.vmware.vapi.bindings.server.InvocationContext;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.ApiInterfaceSkeleton;
import com.vmware.vapi.internal.bindings.ApiMethodSkeleton;
import com.vmware.vapi.internal.bindings.server.impl.AsyncContextImpl;
import java.util.Collection;
import org.apache.commons.lang.Validate;

public class ProviderApiInterface extends ApiInterfaceSkeleton {
   private ProviderProvider impl;

   public ProviderApiInterface() {
      this((Class)null);
   }

   public ProviderApiInterface(Class<? extends ProviderProvider> implClass) {
      this((ProviderProvider)createImplInstance(implClass, "com.vmware.vapi.std.introspection.impl.ProviderImpl", ProviderProvider.class));
   }

   public ProviderApiInterface(ProviderProvider impl) {
      super("com.vmware.vapi.std.introspection.provider");
      Validate.notNull(impl);
      this.impl = impl;
      this.registerMethod(new ProviderApiInterface.GetApiMethod());
   }

   private class GetApiMethod extends ApiMethodSkeleton {
      public GetApiMethod() {
         super(ProviderApiInterface.this.getIdentifier(), "get", ProviderDefinitions.__getInput, ProviderDefinitions.__getOutput, ProviderApiInterface.this.getTypeConverter(), (Collection)null, MethodDefinition.TaskSupport.NONE);
      }

      public void doInvoke(InvocationContext invocationContext, StructValue inStruct, AsyncHandle<MethodResult> asyncHandle) {
         ProviderApiInterface.this.impl.get(new AsyncContextImpl(ProviderApiInterface.this.getTypeConverter(), ProviderDefinitions.__getOutput, invocationContext, asyncHandle, this));
      }
   }
}

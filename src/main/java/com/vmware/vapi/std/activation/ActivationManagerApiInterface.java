package com.vmware.vapi.std.activation;

import com.vmware.vapi.bindings.server.InvocationContext;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.ApiInterfaceSkeleton;
import com.vmware.vapi.internal.bindings.ApiMethodSkeleton;
import com.vmware.vapi.internal.bindings.StructValueExtractor;
import com.vmware.vapi.internal.bindings.server.impl.AsyncContextImpl;
import java.util.Arrays;
import org.apache.commons.lang.Validate;

public class ActivationManagerApiInterface extends ApiInterfaceSkeleton {
   private ActivationManagerProvider impl;

   public ActivationManagerApiInterface() {
      this((Class)null);
   }

   public ActivationManagerApiInterface(Class<? extends ActivationManagerProvider> implClass) {
      this((ActivationManagerProvider)createImplInstance(implClass, "com.vmware.vapi.std.activation.impl.ActivationManagerImpl", ActivationManagerProvider.class));
   }

   public ActivationManagerApiInterface(ActivationManagerProvider impl) {
      super("com.vmware.vapi.std.activation.activation_manager");
      Validate.notNull(impl);
      this.impl = impl;
      this.registerMethod(new ActivationManagerApiInterface.CancelApiMethod());
   }

   private class CancelApiMethod extends ApiMethodSkeleton {
      public CancelApiMethod() {
         super(ActivationManagerApiInterface.this.getIdentifier(), "cancel", ActivationManagerDefinitions.__cancelInput, ActivationManagerDefinitions.__cancelOutput, ActivationManagerApiInterface.this.getTypeConverter(), Arrays.asList(new TypeReference<StructType>() {
            public StructType resolve() {
               return com.vmware.vapi.std.errors.StructDefinitions.notFound;
            }
         }), MethodDefinition.TaskSupport.NONE);
      }

      public void doInvoke(InvocationContext invocationContext, StructValue inStruct, AsyncHandle<MethodResult> asyncHandle) {
         StructValueExtractor extr = new StructValueExtractor(inStruct, ActivationManagerDefinitions.__cancelInput, ActivationManagerApiInterface.this.getTypeConverter());
         String activationId = (String)extr.valueForField("activation_id");
         ActivationManagerApiInterface.this.impl.cancel(activationId, new AsyncContextImpl(ActivationManagerApiInterface.this.getTypeConverter(), ActivationManagerDefinitions.__cancelOutput, invocationContext, asyncHandle, this));
      }
   }
}

package com.vmware.vapi.std.activation;

import com.vmware.vapi.bindings.server.InvocationContext;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.data.VoidValue;
import com.vmware.vapi.internal.bindings.ApiInterfaceSkeleton;
import com.vmware.vapi.internal.bindings.ApiMethodSkeleton;
import com.vmware.vapi.internal.bindings.StructValueExtractor;
import java.util.Arrays;
import org.apache.commons.lang.Validate;

public class ActivationManagerSyncApiInterface extends ApiInterfaceSkeleton {
   private ActivationManagerSyncProvider impl;

   public ActivationManagerSyncApiInterface() {
      this((Class)null);
   }

   public ActivationManagerSyncApiInterface(Class<? extends ActivationManagerSyncProvider> implClass) {
      this((ActivationManagerSyncProvider)createImplInstance(implClass, "com.vmware.vapi.std.activation.impl.ActivationManagerImpl", ActivationManagerSyncProvider.class));
   }

   public ActivationManagerSyncApiInterface(ActivationManagerSyncProvider impl) {
      super("com.vmware.vapi.std.activation.activation_manager");
      Validate.notNull(impl);
      this.impl = impl;
      this.registerMethod(new ActivationManagerSyncApiInterface.CancelApiMethod());
   }

   private class CancelApiMethod extends ApiMethodSkeleton {
      public CancelApiMethod() {
         super(ActivationManagerSyncApiInterface.this.getIdentifier(), "cancel", ActivationManagerDefinitions.__cancelInput, ActivationManagerDefinitions.__cancelOutput, ActivationManagerSyncApiInterface.this.getTypeConverter(), Arrays.asList(new TypeReference<StructType>() {
            public StructType resolve() {
               return com.vmware.vapi.std.errors.StructDefinitions.notFound;
            }
         }), MethodDefinition.TaskSupport.NONE);
      }

      public void doInvoke(InvocationContext invocationContext, StructValue inStruct, AsyncHandle<MethodResult> asyncHandle) {
         StructValueExtractor extr = new StructValueExtractor(inStruct, ActivationManagerDefinitions.__cancelInput, ActivationManagerSyncApiInterface.this.getTypeConverter());
         String activationId = (String)extr.valueForField("activation_id");

         try {
            ActivationManagerSyncApiInterface.this.impl.cancel(activationId, invocationContext);
            asyncHandle.setResult(MethodResult.newResult(VoidValue.getInstance()));
         } catch (RuntimeException var7) {
            asyncHandle.setResult(MethodResult.newErrorResult(this.toErrorValue(var7)));
         }

      }
   }
}

package com.vmware.vapi.std.introspection;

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
import java.util.Arrays;
import org.apache.commons.lang.Validate;

public class OperationSyncApiInterface extends ApiInterfaceSkeleton {
   private OperationSyncProvider impl;

   public OperationSyncApiInterface() {
      this((Class)null);
   }

   public OperationSyncApiInterface(Class<? extends OperationSyncProvider> implClass) {
      this((OperationSyncProvider)createImplInstance(implClass, "com.vmware.vapi.std.introspection.impl.OperationImpl", OperationSyncProvider.class));
   }

   public OperationSyncApiInterface(OperationSyncProvider impl) {
      super("com.vmware.vapi.std.introspection.operation");
      Validate.notNull(impl);
      this.impl = impl;
      this.registerMethod(new OperationSyncApiInterface.ListApiMethod());
      this.registerMethod(new OperationSyncApiInterface.GetApiMethod());
   }

   private class GetApiMethod extends ApiMethodSkeleton {
      public GetApiMethod() {
         super(OperationSyncApiInterface.this.getIdentifier(), "get", OperationDefinitions.__getInput, OperationDefinitions.__getOutput, OperationSyncApiInterface.this.getTypeConverter(), Arrays.asList(new TypeReference<StructType>() {
            public StructType resolve() {
               return com.vmware.vapi.std.errors.StructDefinitions.notFound;
            }
         }), MethodDefinition.TaskSupport.NONE);
      }

      public void doInvoke(InvocationContext invocationContext, StructValue inStruct, AsyncHandle<MethodResult> asyncHandle) {
         StructValueExtractor extr = new StructValueExtractor(inStruct, OperationDefinitions.__getInput, OperationSyncApiInterface.this.getTypeConverter());
         String serviceId = (String)extr.valueForField("service_id");
         String operationId = (String)extr.valueForField("operation_id");

         try {
            asyncHandle.setResult(MethodResult.newResult(OperationSyncApiInterface.this.getTypeConverter().convertToVapi(OperationSyncApiInterface.this.impl.get(serviceId, operationId, invocationContext), OperationDefinitions.__getOutput)));
         } catch (RuntimeException var8) {
            asyncHandle.setResult(MethodResult.newErrorResult(this.toErrorValue(var8)));
         }

      }
   }

   private class ListApiMethod extends ApiMethodSkeleton {
      public ListApiMethod() {
         super(OperationSyncApiInterface.this.getIdentifier(), "list", OperationDefinitions.__listInput, OperationDefinitions.__listOutput, OperationSyncApiInterface.this.getTypeConverter(), Arrays.asList(new TypeReference<StructType>() {
            public StructType resolve() {
               return com.vmware.vapi.std.errors.StructDefinitions.notFound;
            }
         }), MethodDefinition.TaskSupport.NONE);
      }

      public void doInvoke(InvocationContext invocationContext, StructValue inStruct, AsyncHandle<MethodResult> asyncHandle) {
         StructValueExtractor extr = new StructValueExtractor(inStruct, OperationDefinitions.__listInput, OperationSyncApiInterface.this.getTypeConverter());
         String serviceId = (String)extr.valueForField("service_id");

         try {
            asyncHandle.setResult(MethodResult.newResult(OperationSyncApiInterface.this.getTypeConverter().convertToVapi(OperationSyncApiInterface.this.impl.list(serviceId, invocationContext), OperationDefinitions.__listOutput)));
         } catch (RuntimeException var7) {
            asyncHandle.setResult(MethodResult.newErrorResult(this.toErrorValue(var7)));
         }

      }
   }
}

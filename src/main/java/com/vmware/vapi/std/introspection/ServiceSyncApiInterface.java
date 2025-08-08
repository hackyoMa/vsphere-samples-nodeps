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
import java.util.Collection;
import org.apache.commons.lang.Validate;

public class ServiceSyncApiInterface extends ApiInterfaceSkeleton {
   private ServiceSyncProvider impl;

   public ServiceSyncApiInterface() {
      this((Class)null);
   }

   public ServiceSyncApiInterface(Class<? extends ServiceSyncProvider> implClass) {
      this((ServiceSyncProvider)createImplInstance(implClass, "com.vmware.vapi.std.introspection.impl.ServiceImpl", ServiceSyncProvider.class));
   }

   public ServiceSyncApiInterface(ServiceSyncProvider impl) {
      super("com.vmware.vapi.std.introspection.service");
      Validate.notNull(impl);
      this.impl = impl;
      this.registerMethod(new ServiceSyncApiInterface.ListApiMethod());
      this.registerMethod(new ServiceSyncApiInterface.GetApiMethod());
   }

   private class GetApiMethod extends ApiMethodSkeleton {
      public GetApiMethod() {
         super(ServiceSyncApiInterface.this.getIdentifier(), "get", ServiceDefinitions.__getInput, ServiceDefinitions.__getOutput, ServiceSyncApiInterface.this.getTypeConverter(), Arrays.asList(new TypeReference<StructType>() {
            public StructType resolve() {
               return com.vmware.vapi.std.errors.StructDefinitions.notFound;
            }
         }), MethodDefinition.TaskSupport.NONE);
      }

      public void doInvoke(InvocationContext invocationContext, StructValue inStruct, AsyncHandle<MethodResult> asyncHandle) {
         StructValueExtractor extr = new StructValueExtractor(inStruct, ServiceDefinitions.__getInput, ServiceSyncApiInterface.this.getTypeConverter());
         String id = (String)extr.valueForField("id");

         try {
            asyncHandle.setResult(MethodResult.newResult(ServiceSyncApiInterface.this.getTypeConverter().convertToVapi(ServiceSyncApiInterface.this.impl.get(id, invocationContext), ServiceDefinitions.__getOutput)));
         } catch (RuntimeException var7) {
            asyncHandle.setResult(MethodResult.newErrorResult(this.toErrorValue(var7)));
         }

      }
   }

   private class ListApiMethod extends ApiMethodSkeleton {
      public ListApiMethod() {
         super(ServiceSyncApiInterface.this.getIdentifier(), "list", ServiceDefinitions.__listInput, ServiceDefinitions.__listOutput, ServiceSyncApiInterface.this.getTypeConverter(), (Collection)null, MethodDefinition.TaskSupport.NONE);
      }

      public void doInvoke(InvocationContext invocationContext, StructValue inStruct, AsyncHandle<MethodResult> asyncHandle) {
         try {
            asyncHandle.setResult(MethodResult.newResult(ServiceSyncApiInterface.this.getTypeConverter().convertToVapi(ServiceSyncApiInterface.this.impl.list(invocationContext), ServiceDefinitions.__listOutput)));
         } catch (RuntimeException var5) {
            asyncHandle.setResult(MethodResult.newErrorResult(this.toErrorValue(var5)));
         }

      }
   }
}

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
import com.vmware.vapi.internal.bindings.server.impl.AsyncContextImpl;
import java.util.Arrays;
import java.util.Collection;
import org.apache.commons.lang.Validate;

public class ServiceApiInterface extends ApiInterfaceSkeleton {
   private ServiceProvider impl;

   public ServiceApiInterface() {
      this((Class)null);
   }

   public ServiceApiInterface(Class<? extends ServiceProvider> implClass) {
      this((ServiceProvider)createImplInstance(implClass, "com.vmware.vapi.std.introspection.impl.ServiceImpl", ServiceProvider.class));
   }

   public ServiceApiInterface(ServiceProvider impl) {
      super("com.vmware.vapi.std.introspection.service");
      Validate.notNull(impl);
      this.impl = impl;
      this.registerMethod(new ServiceApiInterface.ListApiMethod());
      this.registerMethod(new ServiceApiInterface.GetApiMethod());
   }

   private class GetApiMethod extends ApiMethodSkeleton {
      public GetApiMethod() {
         super(ServiceApiInterface.this.getIdentifier(), "get", ServiceDefinitions.__getInput, ServiceDefinitions.__getOutput, ServiceApiInterface.this.getTypeConverter(), Arrays.asList(new TypeReference<StructType>() {
            public StructType resolve() {
               return com.vmware.vapi.std.errors.StructDefinitions.notFound;
            }
         }), MethodDefinition.TaskSupport.NONE);
      }

      public void doInvoke(InvocationContext invocationContext, StructValue inStruct, AsyncHandle<MethodResult> asyncHandle) {
         StructValueExtractor extr = new StructValueExtractor(inStruct, ServiceDefinitions.__getInput, ServiceApiInterface.this.getTypeConverter());
         String id = (String)extr.valueForField("id");
         ServiceApiInterface.this.impl.get(id, new AsyncContextImpl(ServiceApiInterface.this.getTypeConverter(), ServiceDefinitions.__getOutput, invocationContext, asyncHandle, this));
      }
   }

   private class ListApiMethod extends ApiMethodSkeleton {
      public ListApiMethod() {
         super(ServiceApiInterface.this.getIdentifier(), "list", ServiceDefinitions.__listInput, ServiceDefinitions.__listOutput, ServiceApiInterface.this.getTypeConverter(), (Collection)null, MethodDefinition.TaskSupport.NONE);
      }

      public void doInvoke(InvocationContext invocationContext, StructValue inStruct, AsyncHandle<MethodResult> asyncHandle) {
         ServiceApiInterface.this.impl.list(new AsyncContextImpl(ServiceApiInterface.this.getTypeConverter(), ServiceDefinitions.__listOutput, invocationContext, asyncHandle, this));
      }
   }
}

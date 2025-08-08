package com.vmware.vcenter.storage.policies.compliance;

import com.vmware.vapi.bindings.StubConfigurationBase;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.internal.bindings.StructValueBuilder;
import com.vmware.vapi.internal.bindings.Stub;
import com.vmware.vapi.internal.bindings.TypeConverter;
import java.util.Arrays;
import java.util.Map;

public class VMStub extends Stub implements VM {
   public VMStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.storage.policies.compliance.VM"), config);
   }

   public VMStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Map<String, VMTypes.Info> list(VMTypes.FilterSpec filter) {
      return this.list(filter, (InvocationConfig)null);
   }

   public Map<String, VMTypes.Info> list(VMTypes.FilterSpec filter, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(VMDefinitions.__listInput, this.converter);
      strBuilder.addStructField("filter", filter);
      Map<String, VMTypes.Info> result = null;
      result = (Map)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, VMDefinitions.__listInput, VMDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unableToAllocateResource;
         }
      }), invocationConfig);
      return result;
   }

   public void list(VMTypes.FilterSpec filter, AsyncCallback<Map<String, VMTypes.Info>> asyncCallback) {
      this.list(filter, asyncCallback, (InvocationConfig)null);
   }

   public void list(VMTypes.FilterSpec filter, AsyncCallback<Map<String, VMTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(VMDefinitions.__listInput, this.converter);
      strBuilder.addStructField("filter", filter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, VMDefinitions.__listInput, VMDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unableToAllocateResource;
         }
      }), invocationConfig, asyncCallback);
   }
}

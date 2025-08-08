package com.vmware.vcenter.vm.guest;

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

public class IdentityStub extends Stub implements Identity {
   public IdentityStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.vm.guest.identity"), config);
   }

   public IdentityStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public IdentityTypes.Info get(String vm) {
      return this.get(vm, (InvocationConfig)null);
   }

   public IdentityTypes.Info get(String vm, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(IdentityDefinitions.__getInput, this.converter);
      strBuilder.addStructField("vm", vm);
      IdentityTypes.Info result = null;
      result = (IdentityTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, IdentityDefinitions.__getInput, IdentityDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String vm, AsyncCallback<IdentityTypes.Info> asyncCallback) {
      this.get(vm, asyncCallback, (InvocationConfig)null);
   }

   public void get(String vm, AsyncCallback<IdentityTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(IdentityDefinitions.__getInput, this.converter);
      strBuilder.addStructField("vm", vm);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, IdentityDefinitions.__getInput, IdentityDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }), invocationConfig, asyncCallback);
   }
}

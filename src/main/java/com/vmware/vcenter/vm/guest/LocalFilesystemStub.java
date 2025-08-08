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
import java.util.Map;

public class LocalFilesystemStub extends Stub implements LocalFilesystem {
   public LocalFilesystemStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.vm.guest.local_filesystem"), config);
   }

   public LocalFilesystemStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Map<String, LocalFilesystemTypes.Info> get(String vm) {
      return this.get(vm, (InvocationConfig)null);
   }

   public Map<String, LocalFilesystemTypes.Info> get(String vm, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalFilesystemDefinitions.__getInput, this.converter);
      strBuilder.addStructField("vm", vm);
      Map<String, LocalFilesystemTypes.Info> result = null;
      result = (Map)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, LocalFilesystemDefinitions.__getInput, LocalFilesystemDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String vm, AsyncCallback<Map<String, LocalFilesystemTypes.Info>> asyncCallback) {
      this.get(vm, asyncCallback, (InvocationConfig)null);
   }

   public void get(String vm, AsyncCallback<Map<String, LocalFilesystemTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalFilesystemDefinitions.__getInput, this.converter);
      strBuilder.addStructField("vm", vm);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, LocalFilesystemDefinitions.__getInput, LocalFilesystemDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

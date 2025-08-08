package com.vmware.appliance.networking;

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
import java.util.List;

public class InterfacesStub extends Stub implements Interfaces {
   public InterfacesStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.networking.interfaces"), config);
   }

   public InterfacesStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<InterfacesTypes.InterfaceInfo> list() {
      return this.list((InvocationConfig)null);
   }

   public List<InterfacesTypes.InterfaceInfo> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(InterfacesDefinitions.__listInput, this.converter);
      List<InterfacesTypes.InterfaceInfo> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, InterfacesDefinitions.__listInput, InterfacesDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<InterfacesTypes.InterfaceInfo>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<InterfacesTypes.InterfaceInfo>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(InterfacesDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, InterfacesDefinitions.__listInput, InterfacesDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public InterfacesTypes.InterfaceInfo get(String interfaceName) {
      return this.get(interfaceName, (InvocationConfig)null);
   }

   public InterfacesTypes.InterfaceInfo get(String interfaceName, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(InterfacesDefinitions.__getInput, this.converter);
      strBuilder.addStructField("interface_name", interfaceName);
      InterfacesTypes.InterfaceInfo result = null;
      result = (InterfacesTypes.InterfaceInfo)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, InterfacesDefinitions.__getInput, InterfacesDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String interfaceName, AsyncCallback<InterfacesTypes.InterfaceInfo> asyncCallback) {
      this.get(interfaceName, asyncCallback, (InvocationConfig)null);
   }

   public void get(String interfaceName, AsyncCallback<InterfacesTypes.InterfaceInfo> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(InterfacesDefinitions.__getInput, this.converter);
      strBuilder.addStructField("interface_name", interfaceName);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, InterfacesDefinitions.__getInput, InterfacesDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}

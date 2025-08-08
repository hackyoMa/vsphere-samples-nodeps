package com.vmware.appliance;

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

public class NetworkingStub extends Stub implements Networking {
   public NetworkingStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.networking"), config);
   }

   public NetworkingStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public NetworkingTypes.Info get() {
      return this.get((InvocationConfig)null);
   }

   public NetworkingTypes.Info get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NetworkingDefinitions.__getInput, this.converter);
      NetworkingTypes.Info result = null;
      result = (NetworkingTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, NetworkingDefinitions.__getInput, NetworkingDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<NetworkingTypes.Info> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<NetworkingTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NetworkingDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, NetworkingDefinitions.__getInput, NetworkingDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void update(NetworkingTypes.UpdateSpec spec) {
      this.update(spec, (InvocationConfig)null);
   }

   public void update(NetworkingTypes.UpdateSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NetworkingDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, NetworkingDefinitions.__updateInput, NetworkingDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void update(NetworkingTypes.UpdateSpec spec, AsyncCallback<Void> asyncCallback) {
      this.update(spec, asyncCallback, (InvocationConfig)null);
   }

   public void update(NetworkingTypes.UpdateSpec spec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NetworkingDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, NetworkingDefinitions.__updateInput, NetworkingDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void reset() {
      this.reset((InvocationConfig)null);
   }

   public void reset(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NetworkingDefinitions.__resetInput, this.converter);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "reset"), strBuilder, NetworkingDefinitions.__resetInput, NetworkingDefinitions.__resetOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void reset(AsyncCallback<Void> asyncCallback) {
      this.reset(asyncCallback, (InvocationConfig)null);
   }

   public void reset(AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NetworkingDefinitions.__resetInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "reset"), strBuilder, NetworkingDefinitions.__resetInput, NetworkingDefinitions.__resetOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}

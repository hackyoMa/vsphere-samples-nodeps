package com.vmware.vapi.std.activation;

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

public class ActivationManagerStub extends Stub implements ActivationManager {
   public ActivationManagerStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.std.activation.activation_manager"), config);
   }

   public ActivationManagerStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void cancel(String activationId) {
      this.cancel(activationId, (InvocationConfig)null);
   }

   public void cancel(String activationId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ActivationManagerDefinitions.__cancelInput, this.converter);
      strBuilder.addStructField("activation_id", activationId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, ActivationManagerDefinitions.__cancelInput, ActivationManagerDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
   }

   public void cancel(String activationId, AsyncCallback<Void> asyncCallback) {
      this.cancel(activationId, asyncCallback, (InvocationConfig)null);
   }

   public void cancel(String activationId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ActivationManagerDefinitions.__cancelInput, this.converter);
      strBuilder.addStructField("activation_id", activationId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, ActivationManagerDefinitions.__cancelInput, ActivationManagerDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}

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
import java.util.List;

public class HealthStub extends Stub implements Health {
   public HealthStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.health"), config);
   }

   public HealthStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<Notification> messages(String item) {
      return this.messages(item, (InvocationConfig)null);
   }

   public List<Notification> messages(String item, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(HealthDefinitions.__messagesInput, this.converter);
      strBuilder.addStructField("item", item);
      List<Notification> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "messages"), strBuilder, HealthDefinitions.__messagesInput, HealthDefinitions.__messagesOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void messages(String item, AsyncCallback<List<Notification>> asyncCallback) {
      this.messages(item, asyncCallback, (InvocationConfig)null);
   }

   public void messages(String item, AsyncCallback<List<Notification>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(HealthDefinitions.__messagesInput, this.converter);
      strBuilder.addStructField("item", item);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "messages"), strBuilder, HealthDefinitions.__messagesInput, HealthDefinitions.__messagesOutput, Arrays.asList(new TypeReference<StructType>() {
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

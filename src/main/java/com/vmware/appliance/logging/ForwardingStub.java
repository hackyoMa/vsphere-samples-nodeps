package com.vmware.appliance.logging;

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
import java.util.Collection;
import java.util.List;

public class ForwardingStub extends Stub implements Forwarding {
   public ForwardingStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.logging.forwarding"), config);
   }

   public ForwardingStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<ForwardingTypes.ConnectionStatus> test(Boolean sendTestMessage) {
      return this.test(sendTestMessage, (InvocationConfig)null);
   }

   public List<ForwardingTypes.ConnectionStatus> test(Boolean sendTestMessage, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ForwardingDefinitions.__testInput, this.converter);
      strBuilder.addStructField("send_test_message", sendTestMessage);
      List<ForwardingTypes.ConnectionStatus> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "test"), strBuilder, ForwardingDefinitions.__testInput, ForwardingDefinitions.__testOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void test(Boolean sendTestMessage, AsyncCallback<List<ForwardingTypes.ConnectionStatus>> asyncCallback) {
      this.test(sendTestMessage, asyncCallback, (InvocationConfig)null);
   }

   public void test(Boolean sendTestMessage, AsyncCallback<List<ForwardingTypes.ConnectionStatus>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ForwardingDefinitions.__testInput, this.converter);
      strBuilder.addStructField("send_test_message", sendTestMessage);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "test"), strBuilder, ForwardingDefinitions.__testInput, ForwardingDefinitions.__testOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public void set(List<ForwardingTypes.Config> cfgList) {
      this.set(cfgList, (InvocationConfig)null);
   }

   public void set(List<ForwardingTypes.Config> cfgList, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ForwardingDefinitions.__setInput, this.converter);
      strBuilder.addStructField("cfg_list", cfgList);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, ForwardingDefinitions.__setInput, ForwardingDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unableToAllocateResource;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(List<ForwardingTypes.Config> cfgList, AsyncCallback<Void> asyncCallback) {
      this.set(cfgList, asyncCallback, (InvocationConfig)null);
   }

   public void set(List<ForwardingTypes.Config> cfgList, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ForwardingDefinitions.__setInput, this.converter);
      strBuilder.addStructField("cfg_list", cfgList);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, ForwardingDefinitions.__setInput, ForwardingDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unableToAllocateResource;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<ForwardingTypes.Config> get() {
      return this.get((InvocationConfig)null);
   }

   public List<ForwardingTypes.Config> get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ForwardingDefinitions.__getInput, this.converter);
      List<ForwardingTypes.Config> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ForwardingDefinitions.__getInput, ForwardingDefinitions.__getOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void get(AsyncCallback<List<ForwardingTypes.Config>> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<List<ForwardingTypes.Config>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ForwardingDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ForwardingDefinitions.__getInput, ForwardingDefinitions.__getOutput, (Collection)null, invocationConfig, asyncCallback);
   }
}

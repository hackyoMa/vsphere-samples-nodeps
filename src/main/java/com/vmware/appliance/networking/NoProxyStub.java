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

public class NoProxyStub extends Stub implements NoProxy {
   public NoProxyStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.networking.no_proxy"), config);
   }

   public NoProxyStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void set(List<String> servers) {
      this.set(servers, (InvocationConfig)null);
   }

   public void set(List<String> servers, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NoProxyDefinitions.__setInput, this.converter);
      strBuilder.addStructField("servers", servers);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, NoProxyDefinitions.__setInput, NoProxyDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(List<String> servers, AsyncCallback<Void> asyncCallback) {
      this.set(servers, asyncCallback, (InvocationConfig)null);
   }

   public void set(List<String> servers, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NoProxyDefinitions.__setInput, this.converter);
      strBuilder.addStructField("servers", servers);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, NoProxyDefinitions.__setInput, NoProxyDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<String> get() {
      return this.get((InvocationConfig)null);
   }

   public List<String> get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NoProxyDefinitions.__getInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, NoProxyDefinitions.__getInput, NoProxyDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<List<String>> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NoProxyDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, NoProxyDefinitions.__getInput, NoProxyDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}

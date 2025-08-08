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
import java.util.Map;

public class ProxyStub extends Stub implements Proxy {
   public ProxyStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.networking.proxy"), config);
   }

   public ProxyStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public ProxyTypes.TestResult test(String host, String protocol, ProxyTypes.Config config) {
      return this.test(host, protocol, config, (InvocationConfig)null);
   }

   public ProxyTypes.TestResult test(String host, String protocol, ProxyTypes.Config config, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProxyDefinitions.__testInput, this.converter);
      strBuilder.addStructField("host", host);
      strBuilder.addStructField("protocol", protocol);
      strBuilder.addStructField("config", config);
      ProxyTypes.TestResult result = null;
      result = (ProxyTypes.TestResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "test"), strBuilder, ProxyDefinitions.__testInput, ProxyDefinitions.__testOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void test(String host, String protocol, ProxyTypes.Config config, AsyncCallback<ProxyTypes.TestResult> asyncCallback) {
      this.test(host, protocol, config, asyncCallback, (InvocationConfig)null);
   }

   public void test(String host, String protocol, ProxyTypes.Config config, AsyncCallback<ProxyTypes.TestResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProxyDefinitions.__testInput, this.converter);
      strBuilder.addStructField("host", host);
      strBuilder.addStructField("protocol", protocol);
      strBuilder.addStructField("config", config);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "test"), strBuilder, ProxyDefinitions.__testInput, ProxyDefinitions.__testOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void set(String protocol, ProxyTypes.Config config) {
      this.set(protocol, config, (InvocationConfig)null);
   }

   public void set(String protocol, ProxyTypes.Config config, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProxyDefinitions.__setInput, this.converter);
      strBuilder.addStructField("protocol", protocol);
      strBuilder.addStructField("config", config);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, ProxyDefinitions.__setInput, ProxyDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(String protocol, ProxyTypes.Config config, AsyncCallback<Void> asyncCallback) {
      this.set(protocol, config, asyncCallback, (InvocationConfig)null);
   }

   public void set(String protocol, ProxyTypes.Config config, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProxyDefinitions.__setInput, this.converter);
      strBuilder.addStructField("protocol", protocol);
      strBuilder.addStructField("config", config);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, ProxyDefinitions.__setInput, ProxyDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete(String protocol) {
      this.delete(protocol, (InvocationConfig)null);
   }

   public void delete(String protocol, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProxyDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("protocol", protocol);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, ProxyDefinitions.__deleteInput, ProxyDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void delete(String protocol, AsyncCallback<Void> asyncCallback) {
      this.delete(protocol, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String protocol, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProxyDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("protocol", protocol);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, ProxyDefinitions.__deleteInput, ProxyDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public Map<ProxyTypes.Protocol, ProxyTypes.Config> list() {
      return this.list((InvocationConfig)null);
   }

   public Map<ProxyTypes.Protocol, ProxyTypes.Config> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProxyDefinitions.__listInput, this.converter);
      Map<ProxyTypes.Protocol, ProxyTypes.Config> result = null;
      result = (Map)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ProxyDefinitions.__listInput, ProxyDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void list(AsyncCallback<Map<ProxyTypes.Protocol, ProxyTypes.Config>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<Map<ProxyTypes.Protocol, ProxyTypes.Config>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProxyDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ProxyDefinitions.__listInput, ProxyDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public ProxyTypes.Config get(String protocol) {
      return this.get(protocol, (InvocationConfig)null);
   }

   public ProxyTypes.Config get(String protocol, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProxyDefinitions.__getInput, this.converter);
      strBuilder.addStructField("protocol", protocol);
      ProxyTypes.Config result = null;
      result = (ProxyTypes.Config)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ProxyDefinitions.__getInput, ProxyDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String protocol, AsyncCallback<ProxyTypes.Config> asyncCallback) {
      this.get(protocol, asyncCallback, (InvocationConfig)null);
   }

   public void get(String protocol, AsyncCallback<ProxyTypes.Config> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProxyDefinitions.__getInput, this.converter);
      strBuilder.addStructField("protocol", protocol);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ProxyDefinitions.__getInput, ProxyDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}

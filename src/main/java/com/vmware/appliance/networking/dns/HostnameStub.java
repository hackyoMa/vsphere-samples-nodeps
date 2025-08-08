package com.vmware.appliance.networking.dns;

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

public class HostnameStub extends Stub implements Hostname {
   public HostnameStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.networking.dns.hostname"), config);
   }

   public HostnameStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public HostnameTypes.TestStatusInfo test(String name) {
      return this.test(name, (InvocationConfig)null);
   }

   public HostnameTypes.TestStatusInfo test(String name, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(HostnameDefinitions.__testInput, this.converter);
      strBuilder.addStructField("name", name);
      HostnameTypes.TestStatusInfo result = null;
      result = (HostnameTypes.TestStatusInfo)this.invokeMethod(new MethodIdentifier(this.ifaceId, "test"), strBuilder, HostnameDefinitions.__testInput, HostnameDefinitions.__testOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void test(String name, AsyncCallback<HostnameTypes.TestStatusInfo> asyncCallback) {
      this.test(name, asyncCallback, (InvocationConfig)null);
   }

   public void test(String name, AsyncCallback<HostnameTypes.TestStatusInfo> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(HostnameDefinitions.__testInput, this.converter);
      strBuilder.addStructField("name", name);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "test"), strBuilder, HostnameDefinitions.__testInput, HostnameDefinitions.__testOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void set(String name) {
      this.set(name, (InvocationConfig)null);
   }

   public void set(String name, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(HostnameDefinitions.__setInput, this.converter);
      strBuilder.addStructField("name", name);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, HostnameDefinitions.__setInput, HostnameDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(String name, AsyncCallback<Void> asyncCallback) {
      this.set(name, asyncCallback, (InvocationConfig)null);
   }

   public void set(String name, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(HostnameDefinitions.__setInput, this.converter);
      strBuilder.addStructField("name", name);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, HostnameDefinitions.__setInput, HostnameDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public String get() {
      return this.get((InvocationConfig)null);
   }

   public String get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(HostnameDefinitions.__getInput, this.converter);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, HostnameDefinitions.__getInput, HostnameDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<String> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(HostnameDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, HostnameDefinitions.__getInput, HostnameDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}

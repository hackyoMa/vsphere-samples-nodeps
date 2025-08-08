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

public class NtpStub extends Stub implements Ntp {
   public NtpStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.ntp"), config);
   }

   public NtpStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<NtpTypes.TestRunStatus> test(List<String> servers) {
      return this.test(servers, (InvocationConfig)null);
   }

   public List<NtpTypes.TestRunStatus> test(List<String> servers, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NtpDefinitions.__testInput, this.converter);
      strBuilder.addStructField("servers", servers);
      List<NtpTypes.TestRunStatus> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "test"), strBuilder, NtpDefinitions.__testInput, NtpDefinitions.__testOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void test(List<String> servers, AsyncCallback<List<NtpTypes.TestRunStatus>> asyncCallback) {
      this.test(servers, asyncCallback, (InvocationConfig)null);
   }

   public void test(List<String> servers, AsyncCallback<List<NtpTypes.TestRunStatus>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NtpDefinitions.__testInput, this.converter);
      strBuilder.addStructField("servers", servers);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "test"), strBuilder, NtpDefinitions.__testInput, NtpDefinitions.__testOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void set(List<String> servers) {
      this.set(servers, (InvocationConfig)null);
   }

   public void set(List<String> servers, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NtpDefinitions.__setInput, this.converter);
      strBuilder.addStructField("servers", servers);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, NtpDefinitions.__setInput, NtpDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(List<String> servers, AsyncCallback<Void> asyncCallback) {
      this.set(servers, asyncCallback, (InvocationConfig)null);
   }

   public void set(List<String> servers, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NtpDefinitions.__setInput, this.converter);
      strBuilder.addStructField("servers", servers);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, NtpDefinitions.__setInput, NtpDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<String> get() {
      return this.get((InvocationConfig)null);
   }

   public List<String> get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NtpDefinitions.__getInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, NtpDefinitions.__getInput, NtpDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
      StructValueBuilder strBuilder = new StructValueBuilder(NtpDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, NtpDefinitions.__getInput, NtpDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}

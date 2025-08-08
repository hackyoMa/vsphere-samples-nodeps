package com.vmware.vapi.metadata.authentication.service;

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
import com.vmware.vapi.metadata.authentication.OperationInfo;
import java.util.Arrays;
import java.util.List;

public class OperationStub extends Stub implements Operation {
   public OperationStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.metadata.authentication.service.operation"), config);
   }

   public OperationStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<String> list(String serviceId) {
      return this.list(serviceId, (InvocationConfig)null);
   }

   public List<String> list(String serviceId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(OperationDefinitions.__listInput, this.converter);
      strBuilder.addStructField("service_id", serviceId);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, OperationDefinitions.__listInput, OperationDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String serviceId, AsyncCallback<List<String>> asyncCallback) {
      this.list(serviceId, asyncCallback, (InvocationConfig)null);
   }

   public void list(String serviceId, AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(OperationDefinitions.__listInput, this.converter);
      strBuilder.addStructField("service_id", serviceId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, OperationDefinitions.__listInput, OperationDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public OperationInfo get(String serviceId, String operationId) {
      return this.get(serviceId, operationId, (InvocationConfig)null);
   }

   public OperationInfo get(String serviceId, String operationId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(OperationDefinitions.__getInput, this.converter);
      strBuilder.addStructField("service_id", serviceId);
      strBuilder.addStructField("operation_id", operationId);
      OperationInfo result = null;
      result = (OperationInfo)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, OperationDefinitions.__getInput, OperationDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String serviceId, String operationId, AsyncCallback<OperationInfo> asyncCallback) {
      this.get(serviceId, operationId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String serviceId, String operationId, AsyncCallback<OperationInfo> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(OperationDefinitions.__getInput, this.converter);
      strBuilder.addStructField("service_id", serviceId);
      strBuilder.addStructField("operation_id", operationId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, OperationDefinitions.__getInput, OperationDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}

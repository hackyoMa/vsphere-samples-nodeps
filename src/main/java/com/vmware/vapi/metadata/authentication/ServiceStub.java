package com.vmware.vapi.metadata.authentication;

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

public class ServiceStub extends Stub implements Service {
   public ServiceStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.metadata.authentication.service"), config);
   }

   public ServiceStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<String> list() {
      return this.list((InvocationConfig)null);
   }

   public List<String> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__listInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ServiceDefinitions.__listInput, ServiceDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ServiceDefinitions.__listInput, ServiceDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public ServiceInfo get(String serviceId) {
      return this.get(serviceId, (InvocationConfig)null);
   }

   public ServiceInfo get(String serviceId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__getInput, this.converter);
      strBuilder.addStructField("service_id", serviceId);
      ServiceInfo result = null;
      result = (ServiceInfo)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ServiceDefinitions.__getInput, ServiceDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String serviceId, AsyncCallback<ServiceInfo> asyncCallback) {
      this.get(serviceId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String serviceId, AsyncCallback<ServiceInfo> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__getInput, this.converter);
      strBuilder.addStructField("service_id", serviceId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ServiceDefinitions.__getInput, ServiceDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}

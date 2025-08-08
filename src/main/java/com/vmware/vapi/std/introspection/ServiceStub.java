package com.vmware.vapi.std.introspection;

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
import java.util.Set;

public class ServiceStub extends Stub implements Service {
   public ServiceStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.std.introspection.service"), config);
   }

   public ServiceStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Set<String> list() {
      return this.list((InvocationConfig)null);
   }

   public Set<String> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__listInput, this.converter);
      Set<String> result = null;
      result = (Set)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ServiceDefinitions.__listInput, ServiceDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<Set<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<Set<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ServiceDefinitions.__listInput, ServiceDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public ServiceTypes.Info get(String id) {
      return this.get(id, (InvocationConfig)null);
   }

   public ServiceTypes.Info get(String id, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__getInput, this.converter);
      strBuilder.addStructField("id", id);
      ServiceTypes.Info result = null;
      result = (ServiceTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ServiceDefinitions.__getInput, ServiceDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String id, AsyncCallback<ServiceTypes.Info> asyncCallback) {
      this.get(id, asyncCallback, (InvocationConfig)null);
   }

   public void get(String id, AsyncCallback<ServiceTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__getInput, this.converter);
      strBuilder.addStructField("id", id);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ServiceDefinitions.__getInput, ServiceDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}

package com.vmware.vapi.metadata.metamodel.resource;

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
import java.util.Set;

public class ModelStub extends Stub implements Model {
   public ModelStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.metadata.metamodel.resource.model"), config);
   }

   public ModelStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Set<String> list(String resourceId) {
      return this.list(resourceId, (InvocationConfig)null);
   }

   public Set<String> list(String resourceId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ModelDefinitions.__listInput, this.converter);
      strBuilder.addStructField("resource_id", resourceId);
      Set<String> result = null;
      result = (Set)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ModelDefinitions.__listInput, ModelDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String resourceId, AsyncCallback<Set<String>> asyncCallback) {
      this.list(resourceId, asyncCallback, (InvocationConfig)null);
   }

   public void list(String resourceId, AsyncCallback<Set<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ModelDefinitions.__listInput, this.converter);
      strBuilder.addStructField("resource_id", resourceId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ModelDefinitions.__listInput, ModelDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}

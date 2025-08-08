package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.StubConfigurationBase;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.internal.bindings.StructValueBuilder;
import com.vmware.vapi.internal.bindings.Stub;
import com.vmware.vapi.internal.bindings.TypeConverter;
import java.util.Collection;
import java.util.Set;

public class ResourceStub extends Stub implements Resource {
   public ResourceStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.metadata.metamodel.resource"), config);
   }

   public ResourceStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Set<String> list() {
      return this.list((InvocationConfig)null);
   }

   public Set<String> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ResourceDefinitions.__listInput, this.converter);
      Set<String> result = null;
      result = (Set)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ResourceDefinitions.__listInput, ResourceDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<Set<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<Set<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ResourceDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ResourceDefinitions.__listInput, ResourceDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }
}

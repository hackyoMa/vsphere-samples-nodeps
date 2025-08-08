package com.vmware.vapi.std.introspection;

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

public class ProviderStub extends Stub implements Provider {
   public ProviderStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.std.introspection.provider"), config);
   }

   public ProviderStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public ProviderTypes.Info get() {
      return this.get((InvocationConfig)null);
   }

   public ProviderTypes.Info get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProviderDefinitions.__getInput, this.converter);
      ProviderTypes.Info result = null;
      result = (ProviderTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ProviderDefinitions.__getInput, ProviderDefinitions.__getOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void get(AsyncCallback<ProviderTypes.Info> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<ProviderTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProviderDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ProviderDefinitions.__getInput, ProviderDefinitions.__getOutput, (Collection)null, invocationConfig, asyncCallback);
   }
}

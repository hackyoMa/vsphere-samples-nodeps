package com.vmware.content;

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
import java.util.List;

public class TypeStub extends Stub implements Type {
   public TypeStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.type"), config);
   }

   public TypeStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<TypeTypes.Info> list() {
      return this.list((InvocationConfig)null);
   }

   public List<TypeTypes.Info> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TypeDefinitions.__listInput, this.converter);
      List<TypeTypes.Info> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, TypeDefinitions.__listInput, TypeDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<TypeTypes.Info>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<TypeTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TypeDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, TypeDefinitions.__listInput, TypeDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }
}

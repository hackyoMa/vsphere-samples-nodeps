package com.vmware.vapi.core;

import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.internal.provider.introspection.ApiIntrospectionStubImpl;
import com.vmware.vapi.provider.introspection.ApiIntrospectionStub;
import java.util.Set;
import org.apache.commons.lang.Validate;

public class ApiProviderStubImpl implements ApiProviderStub {
   private final ApiProvider provider;
   private final ApiIntrospectionStub introspection;

   public ApiProviderStubImpl(ApiProvider provider) {
      Validate.notNull(provider);
      this.provider = provider;
      this.introspection = new ApiIntrospectionStubImpl(provider);
   }

   public void getDefinition(ExecutionContext ctx, AsyncHandle<ProviderDefinition> asyncHandle) {
      this.introspection.getDefinition(ctx, asyncHandle);
   }

   public void getInterfaceIdentifiers(ExecutionContext ctx, AsyncHandle<Set<InterfaceIdentifier>> asyncHandle) {
      this.introspection.getInterfaceIdentifiers(ctx, asyncHandle);
   }

   public void getInterface(ExecutionContext ctx, InterfaceIdentifier iface, AsyncHandle<InterfaceDefinition> asyncHandle) {
      this.introspection.getInterface(ctx, iface, asyncHandle);
   }

   public void getMethod(ExecutionContext ctx, MethodIdentifier method, AsyncHandle<MethodDefinition> asyncHandle) {
      this.introspection.getMethod(ctx, method, asyncHandle);
   }

   public void invoke(String serviceId, String operationId, DataValue input, ExecutionContext ctx, AsyncHandle<MethodResult> asyncHandle) {
      this.provider.invoke(serviceId, operationId, input, ctx, asyncHandle);
   }

   public ProviderDefinition getDefinition() {
      return this.introspection.getDefinition();
   }

   public Set<InterfaceIdentifier> getInterfaceIdentifiers() {
      return this.introspection.getInterfaceIdentifiers();
   }

   public InterfaceDefinition getInterface(InterfaceIdentifier iface) {
      return this.introspection.getInterface(iface);
   }

   public MethodDefinition getMethod(MethodIdentifier method) {
      return this.introspection.getMethod(method);
   }

   public ProviderDefinition getDefinition(ExecutionContext ctx) {
      return this.introspection.getDefinition(ctx);
   }

   public Set<InterfaceIdentifier> getInterfaceIdentifiers(ExecutionContext ctx) {
      return this.introspection.getInterfaceIdentifiers(ctx);
   }

   public InterfaceDefinition getInterface(ExecutionContext ctx, InterfaceIdentifier iface) {
      return this.introspection.getInterface(ctx, iface);
   }

   public MethodDefinition getMethod(ExecutionContext ctx, MethodIdentifier method) {
      return this.introspection.getMethod(ctx, method);
   }

   public MethodResult invoke(String serviceId, String operationId, DataValue input, ExecutionContext ctx) {
      AsyncHandleSyncAdapter<MethodResult> asyncHandle = new AsyncHandleSyncAdapter();
      this.provider.invoke(serviceId, operationId, input, ctx, asyncHandle);
      return (MethodResult)asyncHandle.get();
   }
}

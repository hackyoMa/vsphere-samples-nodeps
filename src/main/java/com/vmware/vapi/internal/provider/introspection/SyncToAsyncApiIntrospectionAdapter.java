package com.vmware.vapi.internal.provider.introspection;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.InterfaceDefinition;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.core.ProviderDefinition;
import com.vmware.vapi.provider.introspection.ApiIntrospection;
import com.vmware.vapi.provider.introspection.SyncApiIntrospection;
import java.util.Set;

public class SyncToAsyncApiIntrospectionAdapter implements ApiIntrospection {
   private final SyncApiIntrospection introspection;

   public SyncToAsyncApiIntrospectionAdapter(SyncApiIntrospection introspection) {
      this.introspection = introspection;
   }

   public void getDefinition(ExecutionContext ctx, AsyncHandle<ProviderDefinition> asyncHandle) {
      try {
         asyncHandle.setResult(this.introspection.getDefinition(ctx));
      } catch (RuntimeException var4) {
         asyncHandle.setError(var4);
      }

   }

   public void getInterfaceIdentifiers(ExecutionContext ctx, AsyncHandle<Set<InterfaceIdentifier>> asyncHandle) {
      try {
         asyncHandle.setResult(this.introspection.getInterfaceIdentifiers(ctx));
      } catch (RuntimeException var4) {
         asyncHandle.setError(var4);
      }

   }

   public void getInterface(ExecutionContext ctx, InterfaceIdentifier ifaceId, AsyncHandle<InterfaceDefinition> asyncHandle) {
      try {
         asyncHandle.setResult(this.introspection.getInterface(ctx, ifaceId));
      } catch (RuntimeException var5) {
         asyncHandle.setError(var5);
      }

   }

   public void getMethod(ExecutionContext ctx, MethodIdentifier methodId, AsyncHandle<MethodDefinition> asyncHandle) {
      try {
         asyncHandle.setResult(this.introspection.getMethod(ctx, methodId));
      } catch (RuntimeException var5) {
         asyncHandle.setError(var5);
      }

   }
}

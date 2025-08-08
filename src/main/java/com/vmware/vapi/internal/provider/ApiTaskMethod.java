package com.vmware.vapi.internal.provider;

import com.vmware.vapi.bindings.server.InvocationContext;
import com.vmware.vapi.bindings.server.impl.InvocationContextImpl;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.DataDefinition;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StringDefinition;
import com.vmware.vapi.provider.ApiMethod;

public class ApiTaskMethod implements ApiMethod {
   private final ApiMethod method;
   private final MethodDefinition definition;

   public ApiTaskMethod(ApiMethod method) {
      this.method = method;
      MethodIdentifier id = new MethodIdentifier(method.getIdentifier().getInterfaceIdentifier(), method.getIdentifier().getName() + "$task");
      this.definition = new MethodDefinition(id, method.getInputDefinition(), StringDefinition.getInstance(), method.getDefinition().getErrorDefinitions(), method.getDefinition().getTaskSupport());
   }

   public MethodIdentifier getIdentifier() {
      return this.definition.getIdentifier();
   }

   public MethodDefinition getDefinition() {
      return this.definition;
   }

   public DataDefinition getInputDefinition() {
      return this.definition.getInputDefinition();
   }

   public DataDefinition getOutputDefinition() {
      return this.definition.getOutputDefinition();
   }

   public void invoke(InvocationContext ctx, DataValue input, AsyncHandle<MethodResult> asyncHandle) {
      InvocationContext invocationContext = new InvocationContextImpl(ctx.getExecutionContext(), true);
      this.method.invoke(invocationContext, input, asyncHandle);
   }
}

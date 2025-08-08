package com.vmware.vapi.provider.introspection;

import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.InterfaceDefinition;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.core.ProviderDefinition;
import java.util.Set;

public interface SyncApiIntrospection {
   ProviderDefinition getDefinition(ExecutionContext var1);

   Set<InterfaceIdentifier> getInterfaceIdentifiers(ExecutionContext var1);

   InterfaceDefinition getInterface(ExecutionContext var1, InterfaceIdentifier var2);

   MethodDefinition getMethod(ExecutionContext var1, MethodIdentifier var2);
}

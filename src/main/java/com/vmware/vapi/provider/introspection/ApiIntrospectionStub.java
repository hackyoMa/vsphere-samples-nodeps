package com.vmware.vapi.provider.introspection;

import com.vmware.vapi.core.InterfaceDefinition;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.core.ProviderDefinition;
import java.util.Set;

public interface ApiIntrospectionStub extends ApiIntrospection, SyncApiIntrospection {
   ProviderDefinition getDefinition();

   Set<InterfaceIdentifier> getInterfaceIdentifiers();

   InterfaceDefinition getInterface(InterfaceIdentifier var1);

   MethodDefinition getMethod(MethodIdentifier var1);
}

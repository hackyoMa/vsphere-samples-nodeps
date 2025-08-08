package com.vmware.vapi.provider.introspection;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.InterfaceDefinition;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.core.ProviderDefinition;
import java.util.Set;

public interface ApiIntrospection {
   void getDefinition(ExecutionContext var1, AsyncHandle<ProviderDefinition> var2);

   void getInterfaceIdentifiers(ExecutionContext var1, AsyncHandle<Set<InterfaceIdentifier>> var2);

   void getInterface(ExecutionContext var1, InterfaceIdentifier var2, AsyncHandle<InterfaceDefinition> var3);

   void getMethod(ExecutionContext var1, MethodIdentifier var2, AsyncHandle<MethodDefinition> var3);
}

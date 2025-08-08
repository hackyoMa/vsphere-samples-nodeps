package com.vmware.vapi.provider;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.InterfaceDefinition;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.DataValue;

public interface ApiInterface {
   InterfaceIdentifier getIdentifier();

   InterfaceDefinition getDefinition();

   MethodDefinition getMethodDefinition(MethodIdentifier var1);

   void invoke(ExecutionContext var1, MethodIdentifier var2, DataValue var3, AsyncHandle<MethodResult> var4);
}

package com.vmware.vapi.core;

import com.vmware.vapi.data.DataValue;

public interface ApiProvider {
   void invoke(String var1, String var2, DataValue var3, ExecutionContext var4, AsyncHandle<MethodResult> var5);
}

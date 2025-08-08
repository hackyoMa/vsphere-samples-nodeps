package com.vmware.vapi.protocol;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.ApiProviderStub;

public interface ProtocolConnection {
   void disconnect();

   ApiProvider getApiProvider();

   ApiProviderStub getApiProviderStub();
}

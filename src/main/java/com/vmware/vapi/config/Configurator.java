package com.vmware.vapi.config;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.protocol.ProtocolHandler;
import java.util.List;

public interface Configurator {
   ApiProvider getApiProvider();

   List<ProtocolHandler> getProtocolHandlers();
}

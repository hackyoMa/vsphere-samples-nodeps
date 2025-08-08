package com.vmware.vapi.internal.client;

import com.vmware.vapi.bindings.StubConfigurationBase;
import com.vmware.vapi.client.Configuration;
import com.vmware.vapi.internal.bindings.TypeConverter;
import com.vmware.vapi.protocol.ProtocolConnection;

public interface Protocol {
   ProtocolConnection getProtocolConnection(String var1, Configuration var2);

   Protocol.ApiProviderCardinality getApiProviderCardinality();

   TypeConverter getTypeConverter(StubConfigurationBase var1);

   public static enum ApiProviderCardinality {
      SINGLE,
      PER_STUB;
   }
}

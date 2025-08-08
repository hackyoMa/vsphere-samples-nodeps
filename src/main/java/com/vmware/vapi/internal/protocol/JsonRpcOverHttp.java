package com.vmware.vapi.internal.protocol;

import com.vmware.vapi.bindings.StubConfigurationBase;
import com.vmware.vapi.client.Configuration;
import com.vmware.vapi.internal.bindings.TypeConverter;
import com.vmware.vapi.internal.client.Protocol;
import com.vmware.vapi.protocol.ClientConfiguration;
import com.vmware.vapi.protocol.HttpConfiguration;
import com.vmware.vapi.protocol.JsonProtocolConnectionFactory;
import com.vmware.vapi.protocol.ProtocolConnection;
import com.vmware.vapi.protocol.ProtocolConnectionFactory;

public class JsonRpcOverHttp implements Protocol {
   private JsonRpcOverHttp() {
   }

   public Protocol.ApiProviderCardinality getApiProviderCardinality() {
      return Protocol.ApiProviderCardinality.SINGLE;
   }

   public ProtocolConnection getProtocolConnection(String url, Configuration config) {
      ProtocolConnectionFactory factory = new JsonProtocolConnectionFactory();
      return factory.getHttpConnection(url, (ClientConfiguration)null, (HttpConfiguration)null);
   }

   public static Protocol getInstance() {
      return new JsonRpcOverHttp();
   }

   public TypeConverter getTypeConverter(StubConfigurationBase stubConfig) {
      return null;
   }
}

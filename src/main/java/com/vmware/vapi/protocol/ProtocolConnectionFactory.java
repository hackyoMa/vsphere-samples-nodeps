package com.vmware.vapi.protocol;

import java.security.KeyStore;

public interface ProtocolConnectionFactory {
   ProtocolConnection getConnection(String var1, String var2, KeyStore var3);

   ProtocolConnection getInsecureConnection(String var1, String var2);

   ProtocolConnection getHttpConnection(String var1, ClientConfiguration var2, HttpConfiguration var3);
}

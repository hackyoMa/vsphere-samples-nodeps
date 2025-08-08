package com.vmware.vapi.protocol.server.rpc.http;

public interface SslEndpoint extends Endpoint {
   String getKeyStoreType();

   String getKeyStorePath();

   String getKeyStorePassword();

   String getKeyAlias();

   String getKeyPassword();

   String getTrustStorePath();

   String getTrustStorePassword();

   void setNeedClientAuth(boolean var1);

   void setWantClientAuth(boolean var1);

   boolean getNeedClientAuth();

   boolean getWantClientAuth();

   String getEnabledProtocols();
}

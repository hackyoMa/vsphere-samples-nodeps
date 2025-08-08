package com.vmware.vapi.internal.protocol.client.rpc.http;

import java.net.Socket;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509KeyManager;
import org.apache.commons.lang.Validate;

final class KeyManagerWrapper extends X509ExtendedKeyManager {
   private final X509KeyManager baseKM;
   private final String alias;

   public KeyManagerWrapper(X509KeyManager baseKM, String alias) {
      Validate.notNull(baseKM);
      this.baseKM = baseKM;
      this.alias = alias;
   }

   public String chooseClientAlias(String[] keyType, Principal[] issuers, Socket socket) {
      if (null == this.alias) {
         return this.baseKM.chooseClientAlias(keyType, issuers, socket);
      } else {
         return this.isAliasFound(keyType, issuers) ? this.alias : null;
      }
   }

   public String chooseServerAlias(String keyType, Principal[] issuers, Socket socket) {
      return this.baseKM.chooseServerAlias(keyType, issuers, socket);
   }

   public X509Certificate[] getCertificateChain(String alias) {
      return this.baseKM.getCertificateChain(alias);
   }

   public String[] getClientAliases(String keyType, Principal[] issuers) {
      return this.baseKM.getClientAliases(keyType, issuers);
   }

   public PrivateKey getPrivateKey(String alias) {
      return this.baseKM.getPrivateKey(alias);
   }

   public String[] getServerAliases(String keyType, Principal[] issuers) {
      return this.baseKM.getServerAliases(keyType, issuers);
   }

   public String chooseEngineClientAlias(String[] keyType, Principal[] issuers, SSLEngine sslEngine) {
      return null != this.alias && this.isAliasFound(keyType, issuers) ? this.alias : super.chooseEngineClientAlias(keyType, issuers, sslEngine);
   }

   private boolean isAliasFound(String[] keyType, Principal[] issuers) {
      for(int i = 0; i < keyType.length; ++i) {
         String[] validAliases = this.baseKM.getClientAliases(keyType[i], issuers);
         if (validAliases != null) {
            for(int j = 0; j < validAliases.length; ++j) {
               if (validAliases[j].equals(this.alias)) {
                  return true;
               }
            }
         }
      }

      return false;
   }
}

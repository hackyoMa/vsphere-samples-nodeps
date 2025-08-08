package com.vmware.vapi.protocol;

import com.vmware.vapi.core.ApiProvider;

public interface ProtocolHandlerFactory {
   ProtocolHandler getProtocolHandler(String var1, String var2, String var3, String var4, String var5, String var6, ApiProvider var7);

   ProtocolHandler getProtocolHandler(String var1, String var2, String var3, String var4, ProtocolHandlerFactory.KeyStoreConfig var5, ProtocolHandlerFactory.TrustStoreConfig var6, ApiProvider var7);

   ProtocolHandler getInsecureProtocolHandler(String var1, String var2, ApiProvider var3);

   public static final class TrustStoreConfig {
      private final String path;
      private final String password;

      public TrustStoreConfig(String path, String password) {
         this.path = path;
         this.password = password;
      }

      public String getPath() {
         return this.path;
      }

      public String getPassword() {
         return this.password;
      }
   }

   public static final class KeyStoreConfig {
      private final String path;
      private final String password;
      private final String keyPassword;

      public KeyStoreConfig(String path, String password, String keyPassword) {
         this.path = path;
         this.password = password;
         this.keyPassword = keyPassword;
      }

      public String getPath() {
         return this.path;
      }

      public String getPassword() {
         return this.password;
      }

      public String getKeyPassword() {
         return this.keyPassword;
      }
   }
}

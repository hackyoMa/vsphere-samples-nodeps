package com.vmware.vapi.internal.dsig.json;

import com.vmware.vapi.CoreException;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.KeyStore.PasswordProtection;
import java.security.KeyStore.PrivateKeyEntry;
import java.security.cert.X509Certificate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KeyStoreHelper {
   private static final String ENTRY_NOT_ACCESSIBLE = "vapi.keystore.entrynotaccessible";
   private static final String JKS_TYPE = "JKS";
   private static final Logger log = LoggerFactory.getLogger(KeyStoreHelper.class);
   private final KeyStore _keyStore;

   public KeyStoreHelper(String storeName, char[] storePass) {
      try {
         this._keyStore = KeyStore.getInstance("JKS");
         FileInputStream keystoreFileStream = new FileInputStream(storeName);

         try {
            this._keyStore.load(keystoreFileStream, storePass);
         } finally {
            keystoreFileStream.close();
         }

      } catch (IOException var9) {
         throw new IllegalArgumentException("Failed to load keystore " + storeName, var9);
      } catch (GeneralSecurityException var10) {
         throw new IllegalArgumentException("Failed to load keystore " + storeName, var10);
      }
   }

   public X509Certificate getCertificate(String certAlias) {
      X509Certificate cert;
      try {
         cert = (X509Certificate)this._keyStore.getCertificate(certAlias);
      } catch (ClassCastException var4) {
         throw new IllegalArgumentException("Entry " + certAlias + " does not correspond to an X.509 certificate", var4);
      } catch (GeneralSecurityException var5) {
         log.debug((String)var5.getMessage(), (Throwable)var5);
         throw new CoreException("vapi.keystore.entrynotaccessible", new String[]{certAlias});
      }

      this.checkEntryAvailable(certAlias, cert);
      return cert;
   }

   public PrivateKey getPrivateKey(String certAlias, char[] pass) {
      PrivateKeyEntry pk;
      try {
         pk = (PrivateKeyEntry)this._keyStore.getEntry(certAlias, new PasswordProtection(pass));
      } catch (ClassCastException var5) {
         throw new IllegalArgumentException("Entry " + certAlias + " does not correspond to a private key", var5);
      } catch (GeneralSecurityException var6) {
         log.debug((String)var6.getMessage(), (Throwable)var6);
         throw new CoreException("vapi.keystore.entrynotaccessible", new String[]{certAlias});
      }

      this.checkEntryAvailable(certAlias, pk);
      return pk.getPrivateKey();
   }

   private void checkEntryAvailable(String certAlias, Object ksObj) {
      if (ksObj == null) {
         throw new IllegalArgumentException("Entry " + certAlias + " not found in store");
      }
   }
}

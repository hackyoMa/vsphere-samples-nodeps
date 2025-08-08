package com.vmware.vapi.dsig.json;

import com.vmware.vapi.internal.dsig.json.KeyStoreHelper;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import org.apache.commons.lang.Validate;

public final class DefaultStsTrustChain implements StsTrustChain {
   private final X509Certificate[] trustedChain;

   private DefaultStsTrustChain(X509Certificate[] trustedChain) {
      assert trustedChain != null && trustedChain.length > 0;

      this.trustedChain = trustedChain;
   }

   public DefaultStsTrustChain() {
      this.trustedChain = null;
   }

   public X509Certificate[] getStsTrustChain() {
      return (X509Certificate[])Arrays.copyOf(this.trustedChain, this.trustedChain.length);
   }

   public static DefaultStsTrustChain loadFromKeystore(String fileName, String password, String certAlias) {
      Validate.notNull(fileName);
      Validate.notNull(certAlias);
      KeyStoreHelper keyStore = new KeyStoreHelper(DefaultStsTrustChain.class.getResource(fileName).getFile(), password == null ? new char[0] : password.toCharArray());
      return new DefaultStsTrustChain(new X509Certificate[]{keyStore.getCertificate(certAlias)});
   }

   public static DefaultStsTrustChain createInstance(X509Certificate[] trustedChain) {
      Validate.notNull(trustedChain);
      return new DefaultStsTrustChain((X509Certificate[])Arrays.copyOf(trustedChain, trustedChain.length));
   }
}

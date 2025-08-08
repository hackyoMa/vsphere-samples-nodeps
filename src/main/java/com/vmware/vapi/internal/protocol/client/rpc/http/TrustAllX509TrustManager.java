package com.vmware.vapi.internal.protocol.client.rpc.http;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class TrustAllX509TrustManager implements X509TrustManager {
   private static Logger logger = LoggerFactory.getLogger(TrustAllX509TrustManager.class);
   private static X509Certificate[] acceptedIssuers = new X509Certificate[0];

   public void checkClientTrusted(X509Certificate[] cert, String authType) throws CertificateException {
      warn();
   }

   public void checkServerTrusted(X509Certificate[] cert, String authType) throws CertificateException {
      warn();
   }

   public X509Certificate[] getAcceptedIssuers() {
      return acceptedIssuers;
   }

   private static void warn() {
      logger.warn("Skipped the validation of a certificate chain due to configuration policy. Your connection is not secure!");
   }
}

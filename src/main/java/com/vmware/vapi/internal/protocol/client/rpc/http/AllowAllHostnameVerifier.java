package com.vmware.vapi.internal.protocol.client.rpc.http;

import java.io.IOException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.apache.http.conn.ssl.X509HostnameVerifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** @deprecated */
@Deprecated
class AllowAllHostnameVerifier implements X509HostnameVerifier {
   private static Logger logger = LoggerFactory.getLogger(AllowAllHostnameVerifier.class);

   public boolean verify(String hostname, SSLSession session) {
      warn(hostname);
      return true;
   }

   public void verify(String host, SSLSocket ssl) throws IOException {
      warn(host);
   }

   public void verify(String host, X509Certificate cert) throws SSLException {
      warn(host);
   }

   public void verify(String host, String[] cns, String[] subjectAlts) throws SSLException {
      warn(host);
   }

   private static void warn(String hostname) {
      logger.warn((String)"Cannot validate the identity of {} due to the hostname-verification being disabled. You are susceptible to man-in-the-middle attacks!", (Object)hostname);
   }
}

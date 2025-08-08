package com.vmware.vapi.internal.protocol.client.rpc.http;

import java.io.IOException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.apache.commons.lang.Validate;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/** @deprecated */
@Deprecated
class VapiHostnameVerifier implements X509HostnameVerifier {
   private final X509HostnameVerifier delegate;

   VapiHostnameVerifier(X509HostnameVerifier delegate) {
      Validate.notNull(delegate);
      this.delegate = delegate;
   }

   public boolean verify(String hostname, SSLSession session) {
      return this.delegate.verify(this.adjust(hostname), (SSLSession)session);
   }

   public void verify(String host, SSLSocket ssl) throws IOException {
      this.delegate.verify(this.adjust(host), ssl);
   }

   public void verify(String host, X509Certificate cert) throws SSLException {
      this.delegate.verify(this.adjust(host), cert);
   }

   public void verify(String host, String[] cns, String[] subjectAlts) throws SSLException {
      this.delegate.verify(this.adjust(host), cns, subjectAlts);
   }

   String adjust(String hostname) {
      return SslClientUtil.stripHostnameBrackets(hostname);
   }
}

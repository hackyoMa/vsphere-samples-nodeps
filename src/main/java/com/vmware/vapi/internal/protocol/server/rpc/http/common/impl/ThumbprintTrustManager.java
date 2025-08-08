package com.vmware.vapi.internal.protocol.server.rpc.http.common.impl;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class ThumbprintTrustManager implements X509TrustManager {
   private X509TrustManager _defaultTrustManager;

   public ThumbprintTrustManager(TrustManager[] trustManagers) {
      this._defaultTrustManager = this.findDefaultTrustManager(trustManagers);
   }

   public boolean isClientTrusted(X509Certificate[] chain, String authType) {
      boolean isTrusted = true;

      try {
         this._defaultTrustManager.checkClientTrusted(chain, authType);
      } catch (CertificateException var5) {
         isTrusted = false;
      }

      return isTrusted;
   }

   public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
   }

   public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
      this._defaultTrustManager.checkServerTrusted(chain, authType);
   }

   public X509Certificate[] getAcceptedIssuers() {
      return new X509Certificate[0];
   }

   private X509TrustManager findDefaultTrustManager(TrustManager[] trustManagers) {
      X509TrustManager x509TrustManager = null;
      TrustManager[] arr$ = trustManagers;
      int len$ = trustManagers.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         TrustManager trustManager = arr$[i$];
         if (trustManager instanceof X509TrustManager) {
            x509TrustManager = (X509TrustManager)trustManager;
            break;
         }
      }

      if (x509TrustManager == null) {
         throw new IllegalStateException("Unable to find default trust manager");
      } else {
         return x509TrustManager;
      }
   }
}

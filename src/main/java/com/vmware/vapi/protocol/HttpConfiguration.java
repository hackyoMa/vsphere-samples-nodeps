package com.vmware.vapi.protocol;

import java.security.KeyStore;
import java.security.cert.CertStore;
import java.util.Objects;
import org.apache.commons.lang.Validate;

public final class HttpConfiguration {
   private final HttpConfiguration.LibType libraryType;
   private final HttpConfiguration.SslConfiguration sslConfig;
   private final int ioThreadCount;
   private final int connectTimeout;
   private final int soTimeout;
   private final int maxConnections;
   private final long keepAlivePeriod;
   private final HttpConfiguration.HeadersProvider headersProvider;

   private HttpConfiguration(HttpConfiguration.LibType libraryType, HttpConfiguration.SslConfiguration sslConfig, int ioThreadCount, int connectTimeout, int soTimeout, int maxConnections, long keepAlivePeriod, HttpConfiguration.HeadersProvider headersProvider) {
      this.libraryType = libraryType;
      this.sslConfig = sslConfig;
      this.ioThreadCount = ioThreadCount;
      this.connectTimeout = connectTimeout;
      this.soTimeout = soTimeout;
      this.maxConnections = maxConnections;
      this.keepAlivePeriod = keepAlivePeriod;
      this.headersProvider = headersProvider;
   }

   public HttpConfiguration.LibType getLibraryType() {
      return this.libraryType;
   }

   public HttpConfiguration.SslConfiguration getSslConfiguration() {
      return this.sslConfig;
   }

   public int getIoThreadCount() {
      return this.ioThreadCount;
   }

   public int getConnectTimeout() {
      return this.connectTimeout;
   }

   public int getSoTimeout() {
      return this.soTimeout;
   }

   public int getMaxConnections() {
      return this.maxConnections;
   }

   public long getKeepAlivePeriod() {
      return this.keepAlivePeriod;
   }

   public HttpConfiguration.HeadersProvider getHeadersProvider() {
      return this.headersProvider;
   }

   // $FF: synthetic method
   HttpConfiguration(HttpConfiguration.LibType x0, HttpConfiguration.SslConfiguration x1, int x2, int x3, int x4, int x5, long x6, HttpConfiguration.HeadersProvider x7, Object x8) {
      this(x0, x1, x2, x3, x4, x5, x6, x7);
   }

   public static class BasicHeader implements HttpConfiguration.Header {
      private final String name;
      private final String value;

      public BasicHeader(String name, String value) {
         Objects.requireNonNull(name, "name cannot be null");
         if ("".equals(name)) {
            throw new IllegalArgumentException("name cannot be empty");
         } else {
            this.name = name;
            this.value = value;
         }
      }

      public String getName() {
         return this.name;
      }

      public String getValue() {
         return this.value;
      }

      public String toString() {
         return String.format("{0}/{1}", this.name, this.value);
      }

      public int hashCode() {
         int result = 31 + this.name.hashCode();
         result = 31 * result + (this.value == null ? 0 : this.value.hashCode());
         return result;
      }

      public boolean equals(Object obj) {
         if (this == obj) {
            return true;
         } else if (obj == null) {
            return false;
         } else if (this.getClass() != obj.getClass()) {
            return false;
         } else {
            HttpConfiguration.BasicHeader other = (HttpConfiguration.BasicHeader)obj;
            if (!this.name.equals(other.name)) {
               return false;
            } else {
               if (this.value == null) {
                  if (other.value != null) {
                     return false;
                  }
               } else if (!this.value.equals(other.value)) {
                  return false;
               }

               return true;
            }
         }
      }
   }

   public interface Header {
      String getName();

      String getValue();
   }

   public interface HeadersProvider {
      Iterable<HttpConfiguration.Header> getHeaders();
   }

   public static final class Builder {
      private static final int DEFAULT_MAX_CONNECTIONS = 20;
      private static final long DEFAULT_KEEP_ALIVE_PERIOD = 45000L;
      private static final int DEFAULT_CONNECT_TIMEOUT = 15000;
      private static final int DEFAULT_SOCKET_TIMEOUT = 0;
      private HttpConfiguration.LibType libraryType;
      private HttpConfiguration.SslConfiguration sslConfig;
      private Integer ioThreadCount;
      private int connectTimeout;
      private int soTimeout;
      private int maxConnections;
      private long keepAlivePeriod;
      private HttpConfiguration.HeadersProvider headersProvider;

      public Builder() {
         this.libraryType = HttpConfiguration.LibType.APACHE_HTTP_CLIENT;
         this.connectTimeout = 15000;
         this.soTimeout = 0;
         this.maxConnections = 20;
         this.keepAlivePeriod = 45000L;
      }

      public HttpConfiguration.Builder setLibraryType(HttpConfiguration.LibType libraryType) {
         Validate.notNull(libraryType);
         this.libraryType = libraryType;
         return this;
      }

      public HttpConfiguration.Builder setSslConfiguration(HttpConfiguration.SslConfiguration sslConfig) {
         this.sslConfig = sslConfig;
         return this;
      }

      public HttpConfiguration.Builder setIoThreadCount(int ioThreadCount) {
         Validate.isTrue(ioThreadCount > 0);
         this.ioThreadCount = ioThreadCount;
         return this;
      }

      public HttpConfiguration.Builder setConnectTimeout(int connectTimeout) {
         Validate.isTrue(connectTimeout >= 0);
         this.connectTimeout = connectTimeout;
         return this;
      }

      public HttpConfiguration.Builder setSoTimeout(int soTimeout) {
         Validate.isTrue(soTimeout >= 0);
         this.soTimeout = soTimeout;
         return this;
      }

      public HttpConfiguration.Builder setMaxConnections(int maxConnections) {
         Validate.isTrue(maxConnections > 0);
         this.maxConnections = maxConnections;
         return this;
      }

      public HttpConfiguration.Builder setKeepAlivePeriod(long keepAlivePeriod) {
         this.keepAlivePeriod = keepAlivePeriod;
         return this;
      }

      public HttpConfiguration.Builder setHeadersProvider(HttpConfiguration.HeadersProvider headersProvider) {
         this.headersProvider = headersProvider;
         return this;
      }

      public HttpConfiguration getConfig() {
         this.validate();
         int ioThreads = this.ioThreadCount == null ? Runtime.getRuntime().availableProcessors() : this.ioThreadCount;
         HttpConfiguration.SslConfiguration nonNullSslConfig = this.sslConfig == null ? HttpConfiguration.SslConfiguration.DEFAULT : this.sslConfig;
         return new HttpConfiguration(this.libraryType, nonNullSslConfig, ioThreads, this.connectTimeout, this.soTimeout, this.maxConnections, this.keepAlivePeriod, this.headersProvider);
      }

      private void validate() {
         if (this.ioThreadCount != null && this.libraryType != HttpConfiguration.LibType.APACHE_HTTP_ASYNC_CLIENT) {
            throw new IllegalStateException("IO thread count setting is not supported for transport based on library " + this.libraryType);
         }
      }
   }

   public static final class KeyStoreConfig {
      private final String keyAlias;
      private final String keyStorePassword;

      public KeyStoreConfig(String keyAlias, String keyStorePassword) {
         Validate.notNull(keyAlias);
         Validate.notNull(keyStorePassword);
         this.keyAlias = keyAlias;
         this.keyStorePassword = keyStorePassword;
      }

      public String getKeyAlias() {
         return this.keyAlias;
      }

      public String getKeyStorePassword() {
         return this.keyStorePassword;
      }
   }

   public static final class SslConfiguration {
      private static final HttpConfiguration.SslConfiguration DEFAULT = (new HttpConfiguration.SslConfiguration.Builder()).getConfig();
      static final String[] DEFAULT_PROTOCOLS = new String[]{"TLSv1", "TLSv1.1", "TLSv1.2"};
      private final KeyStore trustStore;
      private final KeyStore keyStore;
      private final HttpConfiguration.KeyStoreConfig keyStoreConfig;
      private final CertStore crlCertStore;
      private final String[] enabledProtocols;
      private final String[] enabledCipherSuites;
      private final boolean hostnameVerificationDisabled;
      private final boolean certificateValidationDisabled;

      /** @deprecated */
      @Deprecated
      public SslConfiguration(KeyStore trustStore) {
         this(trustStore, (KeyStore)null, (HttpConfiguration.KeyStoreConfig)null);
      }

      /** @deprecated */
      @Deprecated
      public SslConfiguration(KeyStore trustStore, KeyStore keyStore, HttpConfiguration.KeyStoreConfig keyStoreConfig) {
         this(trustStore, keyStore, keyStoreConfig, (CertStore)null);
      }

      /** @deprecated */
      @Deprecated
      public SslConfiguration(KeyStore trustStore, KeyStore keyStore, HttpConfiguration.KeyStoreConfig keyStoreConfig, CertStore crlCertStore) {
         this(trustStore, keyStore, keyStoreConfig, crlCertStore, DEFAULT_PROTOCOLS, (String[])null, false, false);
      }

      private SslConfiguration(KeyStore trustStore, KeyStore keyStore, HttpConfiguration.KeyStoreConfig keyStoreConfig, CertStore crlCertStore, String[] enabledProtocols, String[] enabledCipherSuites, boolean hostnameVerificationDisabled, boolean certificateValidationDisabled) {
         this.trustStore = trustStore;
         this.keyStore = keyStore;
         this.keyStoreConfig = keyStoreConfig;
         this.crlCertStore = crlCertStore;
         this.enabledProtocols = enabledProtocols;
         this.enabledCipherSuites = enabledCipherSuites;
         this.hostnameVerificationDisabled = hostnameVerificationDisabled;
         this.certificateValidationDisabled = certificateValidationDisabled;
         this.validate();
      }

      private void validate() {
         if (this.keyStore != null ^ this.keyStoreConfig != null) {
            throw new IllegalStateException("Key-store and key-store-config should both be set to non-null values for the key-store to work.");
         } else if (this.crlCertStore != null && this.trustStore == null) {
            throw new IllegalStateException("Custom CRL-cert-store cannot be configured along with the default trust-store.");
         } else if (this.certificateValidationDisabled && this.trustStore != null) {
            throw new IllegalStateException("Certificate validation is disabled. Custom trust-store cannot be set.");
         }
      }

      public KeyStore getTrustStore() {
         return this.trustStore;
      }

      public KeyStore getKeyStore() {
         return this.keyStore;
      }

      public HttpConfiguration.KeyStoreConfig getKeyStoreConfig() {
         return this.keyStoreConfig;
      }

      public CertStore getCrlCertStore() {
         return this.crlCertStore;
      }

      public String[] getEnabledProtocols() {
         return this.enabledProtocols;
      }

      public String[] getEnabledCipherSuites() {
         return this.enabledCipherSuites;
      }

      public boolean isHostnameVerificationDisabled() {
         return this.hostnameVerificationDisabled;
      }

      public boolean isCertificateValidationDisabled() {
         return this.certificateValidationDisabled;
      }

      // $FF: synthetic method
      SslConfiguration(KeyStore x0, KeyStore x1, HttpConfiguration.KeyStoreConfig x2, CertStore x3, String[] x4, String[] x5, boolean x6, boolean x7, Object x8) {
         this(x0, x1, x2, x3, x4, x5, x6, x7);
      }

      public static final class Builder {
         private KeyStore trustStore;
         private KeyStore keyStore;
         private HttpConfiguration.KeyStoreConfig keyStoreConfig;
         private CertStore crlCertStore;
         private String[] enabledProtocols;
         private String[] enabledCipherSuites;
         private boolean hostnameVerificationDisabled;
         private boolean certificateValidationDisabled;

         public Builder() {
            this((KeyStore)null);
         }

         public Builder(KeyStore trustStore) {
            this.enabledProtocols = HttpConfiguration.SslConfiguration.DEFAULT_PROTOCOLS;
            this.trustStore = trustStore;
         }

         public HttpConfiguration.SslConfiguration.Builder setTrustStore(KeyStore trustStore) {
            this.trustStore = trustStore;
            return this;
         }

         public HttpConfiguration.SslConfiguration.Builder setKeyStore(KeyStore keyStore) {
            this.keyStore = keyStore;
            return this;
         }

         public HttpConfiguration.SslConfiguration.Builder setKeyStoreConfig(HttpConfiguration.KeyStoreConfig keyStoreConfig) {
            this.keyStoreConfig = keyStoreConfig;
            return this;
         }

         public HttpConfiguration.SslConfiguration.Builder setCrlCertStore(CertStore crlCertStore) {
            this.crlCertStore = crlCertStore;
            return this;
         }

         public HttpConfiguration.SslConfiguration.Builder setEnabledProtocols(String[] enabledProtocols) {
            Validate.notEmpty((Object[])enabledProtocols);
            this.enabledProtocols = enabledProtocols;
            return this;
         }

         public HttpConfiguration.SslConfiguration.Builder setEnabledCipherSuites(String[] enabledCipherSuites) {
            this.enabledCipherSuites = enabledCipherSuites;
            return this;
         }

         public HttpConfiguration.SslConfiguration.Builder disableHostnameVerification() {
            this.hostnameVerificationDisabled = true;
            return this;
         }

         public HttpConfiguration.SslConfiguration.Builder disableCertificateValidation() {
            this.certificateValidationDisabled = true;
            return this;
         }

         public HttpConfiguration.SslConfiguration getConfig() {
            return new HttpConfiguration.SslConfiguration(this.trustStore, this.keyStore, this.keyStoreConfig, this.crlCertStore, this.enabledProtocols, this.enabledCipherSuites, this.hostnameVerificationDisabled, this.certificateValidationDisabled);
         }
      }
   }

   public static enum LibType {
      APACHE_HTTP_CLIENT,
      APACHE_HTTP_ASYNC_CLIENT;
   }
}

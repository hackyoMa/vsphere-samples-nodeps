package com.vmware.vapi.internal.protocol.client.rpc.http;

import com.vmware.vapi.protocol.HttpConfiguration;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponse;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.config.Registry;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.X509HostnameVerifier;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.client.LaxRedirectStrategy;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.protocol.HttpContext;
import org.slf4j.Logger;

public class ApacheBioHttpClientBuilder {
   private static final String HTTP_SHEME = "http";
   private static final String HTTPS_SHEME = "https";
   private PoolingHttpClientConnectionManager connManager;

   public Thread buildConnectionMonitorThread(Logger logger) {
      return new ApacheBioHttpClientBuilder.ConnectionMonitor(this.connManager, logger);
   }

   public CloseableHttpClient buildAndConfigure(final HttpConfiguration httpConfig) {
      this.connManager = this.createConnectionManager(httpConfig);
      RequestConfig requestConfig = RequestConfig.custom().setSocketTimeout(httpConfig.getSoTimeout()).setConnectTimeout(httpConfig.getConnectTimeout()).build();
      HttpClientBuilder builder = HttpClients.custom().setConnectionManager(this.connManager).setUserAgent(ApacheHttpUtil.VAPI_USER_AGENT).setDefaultRequestConfig(requestConfig);
      builder.setKeepAliveStrategy(new ConnectionKeepAliveStrategy() {
         public long getKeepAliveDuration(HttpResponse response, HttpContext context) {
            return httpConfig.getKeepAlivePeriod();
         }
      });
      builder.setRedirectStrategy(new LaxRedirectStrategy());
      HttpConfiguration.HeadersProvider headersProvider = httpConfig.getHeadersProvider();
      if (headersProvider != null) {
         builder.addInterceptorFirst((HttpRequestInterceptor)(new ApacheClientHeadersProvider(headersProvider)));
      }

      return builder.build();
   }

   private PoolingHttpClientConnectionManager createConnectionManager(HttpConfiguration httpConfig) {
      Registry<ConnectionSocketFactory> registry = this.createConnectionSocketFactoryRegistry(httpConfig.getSslConfiguration());
      PoolingHttpClientConnectionManager result = new PoolingHttpClientConnectionManager(registry);
      result.setMaxTotal(httpConfig.getMaxConnections());
      result.setDefaultMaxPerRoute(httpConfig.getMaxConnections());
      return result;
   }

   private Registry<ConnectionSocketFactory> createConnectionSocketFactoryRegistry(HttpConfiguration.SslConfiguration sslConfig) {
      X509HostnameVerifier hostnameVerifier = SslClientUtil.createHostnameVerifier(sslConfig.isHostnameVerificationDisabled(), SSLConnectionSocketFactory.STRICT_HOSTNAME_VERIFIER);
      return RegistryBuilder.<ConnectionSocketFactory>create().register("http", PlainConnectionSocketFactory.INSTANCE).register("https", new SSLConnectionSocketFactory(SslClientUtil.createSslContext(sslConfig), sslConfig.getEnabledProtocols(), sslConfig.getEnabledCipherSuites(), hostnameVerifier)).build();
   }

   public static final class ConnectionMonitor extends Thread {
      private static final String THREAD_NAME = "vAPI-client-connection-monitor-%d";
      private static final AtomicInteger threadCount = new AtomicInteger();
      private final PoolingHttpClientConnectionManager connManager;
      private final Logger logger;

      ConnectionMonitor(PoolingHttpClientConnectionManager connManager, Logger logger) {
         super(String.format("vAPI-client-connection-monitor-%d", threadCount.getAndIncrement()));

         assert connManager != null;

         this.connManager = connManager;
         this.logger = logger;
         this.setDaemon(true);
      }

      public void run() {
         while(true) {
            try {
               if (!this.isInterrupted()) {
                  sleep(10000L);
                  this.connManager.closeExpiredConnections();
                  continue;
               }
            } catch (InterruptedException var2) {
               this.logger.debug("Interrupted, no more connection pool cleanups will be performed.");
            }

            return;
         }
      }
   }
}

package com.vmware.vapi.protocol.server.rpc.http.impl;

import com.vmware.vapi.internal.protocol.server.rpc.http.impl.BasicLifecycleManager;
import com.vmware.vapi.protocol.server.rpc.http.Endpoint;
import com.vmware.vapi.protocol.server.rpc.http.Filter;
import com.vmware.vapi.protocol.server.rpc.http.LifecycleListener;
import com.vmware.vapi.protocol.server.rpc.http.LifecycleManager;
import com.vmware.vapi.protocol.server.rpc.http.Server;
import com.vmware.vapi.protocol.server.rpc.http.ServerConfigurator;
import com.vmware.vapi.protocol.server.rpc.http.Service;
import com.vmware.vapi.protocol.server.rpc.http.StaticContentService;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLSocketFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstractServer implements Server, LifecycleManager {
   protected static final Logger _logger = LoggerFactory.getLogger(AbstractServer.class);
   protected static final Service[] NO_SERVICES = new Service[0];
   protected static final Filter[] NO_FILTERS = new Filter[0];
   public static final int DEFAULT_PORT = 8080;
   protected Endpoint[] _endpoints;
   protected Service[] _services;
   protected Filter[] _filters;
   protected final LifecycleManager _lifecycleManager;
   protected ServerConfigurator _serverConfig;
   private static final String[] ENABLED_SSL_CIPHERS = new String[]{"TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA", "TLS_DHE_DSS_WITH_AES_256_CBC_SHA", "TLS_DH_RSA_WITH_AES_256_CBC_SHA", "TLS_DH_DSS_WITH_AES_256_CBC_SHA", "TLS_RSA_WITH_AES_256_CBC_SHA", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA", "TLS_RSA_WITH_AES_128_CBC_SHA", "TLS_DHE_DSS_WITH_AES_128_CBC_SHA", "TLS_DH_RSA_WITH_AES_128_CBC_SHA", "TLS_DH_DSS_WITH_AES_128_CBC_SHA"};
   private String[] _enabledCiphers;

   protected abstract Service prepareDefaultServlet(StaticContentService var1);

   public AbstractServer() {
      this._enabledCiphers = ENABLED_SSL_CIPHERS;
      this._endpoints = new Endpoint[]{new HttpEndpoint(8080)};
      this._services = NO_SERVICES;
      this._filters = NO_FILTERS;
      this._lifecycleManager = new BasicLifecycleManager();
   }

   public void setEndpoints(Endpoint[] endpoints) {
      validateArray(endpoints);
      this._endpoints = endpoints;
   }

   public void setServices(Service[] services) {
      validateArray(services);
      this._services = services;
      this.prepareStaticContentServices();
   }

   public void setFilters(Filter[] filters) {
      validateArray(filters);
      this._filters = filters;
   }

   public void setServerConfigurator(ServerConfigurator serverConfig) {
      this._serverConfig = serverConfig;
   }

   protected static void validateArray(Object[] array) {
      if (array != null && array.length != 0) {
         for(int i = 0; i < array.length; ++i) {
            if (array[i] == null) {
               throw new IllegalArgumentException("Empty array element at index " + i);
            }
         }

      } else {
         throw new IllegalArgumentException("Empty array");
      }
   }

   protected void prepareStaticContentServices() {
      for(int i = 0; i < this._services.length; ++i) {
         if (this._services[i] instanceof StaticContentServiceImpl) {
            StaticContentService staticSrv = (StaticContentService)this._services[i];
            if (staticSrv.getContentBase() == null) {
               throw new IllegalArgumentException("contentBase must not be null for service " + staticSrv);
            }

            this._services[i] = this.prepareDefaultServlet(staticSrv);
         }
      }

   }

   protected void applyServerConfigurator() {
      if (this._serverConfig != null) {
         if (_logger.isDebugEnabled()) {
            _logger.debug("Applying server configurator " + this._serverConfig + " to server " + this);
         }

         this._serverConfig.configure(this);
      }

   }

   public void addLifecycleListener(LifecycleListener lifecycleListener) {
      this._lifecycleManager.addLifecycleListener(lifecycleListener);
   }

   public void setLifecycleListeners(List<LifecycleListener> lifecycleListeners) {
      this._lifecycleManager.setLifecycleListeners(lifecycleListeners);
   }

   public void shutdown() {
      this._lifecycleManager.shutdown();
   }

   public void shutdownNow() {
      this._lifecycleManager.shutdownNow();
   }

   public void setEnabledSSLCiphers(String[] enabledCiphers) {
      if (enabledCiphers != null && enabledCiphers.length != 0) {
         this._enabledCiphers = enabledCiphers;
      } else {
         throw new NullPointerException("Can not specify empty list");
      }
   }

   protected String[] getDisabledSSLCiphers() {
      SSLSocketFactory sslf = (SSLSocketFactory)SSLSocketFactory.getDefault();
      Set<String> ciphers = new HashSet(Arrays.asList(sslf.getDefaultCipherSuites()));
      ciphers.removeAll(Arrays.asList(this._enabledCiphers));
      return (String[])ciphers.toArray(new String[ciphers.size()]);
   }

   protected String[] getEnabledSSLCiphers() {
      SSLSocketFactory sslf = (SSLSocketFactory)SSLSocketFactory.getDefault();
      Set<String> ciphers = new HashSet(Arrays.asList(sslf.getDefaultCipherSuites()));
      ciphers.retainAll(Arrays.asList(this._enabledCiphers));
      return (String[])ciphers.toArray(new String[ciphers.size()]);
   }
}

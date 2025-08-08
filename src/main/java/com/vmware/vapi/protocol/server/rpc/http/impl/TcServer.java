package com.vmware.vapi.protocol.server.rpc.http.impl;

import com.vmware.vapi.internal.protocol.server.rpc.http.util.FileUtil;
import com.vmware.vapi.internal.protocol.server.rpc.http.util.StringUtil;
import com.vmware.vapi.protocol.server.rpc.http.Endpoint;
import com.vmware.vapi.protocol.server.rpc.http.Filter;
import com.vmware.vapi.protocol.server.rpc.http.InternalException;
import com.vmware.vapi.protocol.server.rpc.http.Service;
import com.vmware.vapi.protocol.server.rpc.http.StaticContentService;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import javax.servlet.HttpConstraintElement;
import javax.servlet.ServletException;
import javax.servlet.ServletSecurityElement;
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;
import org.apache.catalina.Context;
import org.apache.catalina.Executor;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.LifecycleState;
import org.apache.catalina.Wrapper;
import org.apache.catalina.connector.Connector;
import org.apache.catalina.core.AprLifecycleListener;
import org.apache.catalina.core.StandardServer;
import org.apache.catalina.deploy.FilterDef;
import org.apache.catalina.deploy.FilterMap;
import org.apache.catalina.deploy.SecurityConstraint;
import org.apache.catalina.servlets.DefaultServlet;
import org.apache.catalina.startup.Tomcat;
import org.apache.coyote.AbstractProtocol;
import org.apache.coyote.ProtocolHandler;
import org.apache.coyote.http11.Http11NioProtocol;
import org.apache.coyote.http11.Http11Protocol;
import org.apache.tomcat.util.net.jsse.JSSEImplementation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TcServer extends AbstractServer {
   private static final Logger _logger = LoggerFactory.getLogger(TcServer.class);
   public static final String CONN_HOST = "address";
   public static final String CONN_NUM_ACCEPTORS = "acceptorThreadCount";
   public static final String CONN_ACCEPT_QUEUE_SIZE = "acceptCount";
   public static final String CONN_MAX_IDLE_TIME = "connectionTimeout";
   public static final String CONN_SSL_ENABLED = "SSLEnabled";
   public static final String CONN_KEYSTORE_TYPE = "keystoreType";
   public static final String CONN_KEYSTORE_FILE = "keystoreFile";
   public static final String CONN_KEYSTORE_PASS = "keystorePass";
   public static final String CONN_KEYSTORE_PROVIDER = "keystoreProvider";
   public static final String CONN_KEY_PASS = "keyPass";
   public static final String CONN_TRUSTSTORE_TYPE = "truststoreType";
   public static final String CONN_TRUSTSTORE_FILE = "truststoreFile";
   public static final String CONN_TRUSTSTORE_PASS = "truststorePass";
   public static final String CONN_TRUSTSTORE_PROVIDER = "truststoreProvider";
   public static final String CONN_CLIENT_AUTH = "clientAuth";
   public static final String CONN_ALGORITHM = "algorithm";
   public static final String CONN_CIPHERS = "ciphers";
   public static final String CONN_SSL_IMPLEMENTATION = "sslImplementationName";
   public static final String CONN_ENABLED_PROTOCOLS = "sslEnabledProtocols";
   public static final String SERVER = "server";
   public static final String ASYNC_TIMEOUT_KEY = "asyncTimeout";
   private static final long ASYNC_TIMEOUT_NOT_SET = -1000L;
   private Tomcat _server;
   private Context _context;
   private String _staticContentBasePath;
   private Executor _threadPool;
   private long _asyncTimeout = -1000L;

   public void setThreadPool(Executor threadPool) {
      this._threadPool = threadPool;
   }

   public void setAsyncTimeout(long asyncTimeout) {
      this._asyncTimeout = asyncTimeout;
   }

   void prepareToStart() throws Exception {
      this._server = new Tomcat();
      if (this._threadPool != null) {
         this._server.getService().addExecutor(this._threadPool);
      }

      this.createHandler();
      this.createConnectors();
      StandardServer server = (StandardServer)this._server.getServer();
      AprLifecycleListener listener = new AprLifecycleListener();
      listener.setSSLEngine("on");
      server.addLifecycleListener(listener);
      this.applyServerConfigurator();
      if (_logger.isInfoEnabled()) {
         _logger.info("Starting server on " + Arrays.toString(this._endpoints));
      }

   }

   public void start() throws Exception {
      this.prepareToStart();
      this._server.start();
   }

   private void createConnectors() {
      for(int i = 0; i < this._endpoints.length; ++i) {
         Connector connector = null;
         if (this._endpoints[i].getProtocol() == Endpoint.Protocol.HTTP) {
            connector = this.createHttpConnector((HttpEndpoint)this._endpoints[i]);
            connector.setScheme("http");
         } else {
            connector = this.createHttpsConnector((HttpsEndpoint)this._endpoints[i]);
            connector.setScheme("https");
         }

         connector.setProperty("address", this._endpoints[i].getHost());
         connector.setPort(this._endpoints[i].getPort());
         connector.setAttribute("acceptorThreadCount", this._endpoints[i].getNumAcceptors());
         connector.setAttribute("acceptCount", this._endpoints[i].getAcceptQueueSize());
         connector.setAttribute("connectionTimeout", this._endpoints[i].getMaxIdleTime());
         connector.setAttribute("server", "Apache");
         if (this._threadPool != null) {
            ProtocolHandler pHandler = connector.getProtocolHandler();
            if (pHandler instanceof AbstractProtocol) {
               ((AbstractProtocol)pHandler).setExecutor(this._threadPool);
            } else {
               _logger.warn("Cannot inject custom Executor to the connector. A default Executor will be used");
            }
         }

         this._server.getService().addConnector(connector);
         if (i == 0) {
            this._server.setConnector(connector);
         }
      }

   }

   private Connector createHttpConnector(HttpEndpoint endpoint) {
      switch(endpoint.getEndpointType()) {
      case NON_BLOCKING_NIO:
         return new Connector(Http11NioProtocol.class.getName());
      case BLOCKING:
         return new Connector();
      default:
         throw new IllegalArgumentException("Unknown Endpoint type: " + endpoint.getEndpointType());
      }
   }

   private Connector createHttpsConnector(HttpsEndpoint endpoint) {
      Connector connector = null;
      switch(endpoint.getEndpointType()) {
      case NON_BLOCKING_NIO:
         connector = new Connector(Http11NioProtocol.class.getName());
         this.configureSslConnector(connector, endpoint);
         return connector;
      case BLOCKING:
         connector = new Connector(Http11Protocol.class.getName());
         this.configureSslConnector(connector, endpoint);
         return connector;
      default:
         throw new IllegalArgumentException("Unknown Endpoint type: " + endpoint.getEndpointType());
      }
   }

   private void configureSslConnector(Connector connector, HttpsEndpoint endpoint) {
      connector.setSecure(true);
      connector.setProperty("SSLEnabled", "true");
      connector.setProperty("sslImplementationName", JSSEImplementation.class.getName());
      if (endpoint.getKeyStoreType() != null) {
         connector.setProperty("keystoreType", endpoint.getKeyStoreType());
      }

      if (endpoint.getKeyStorePath() != null) {
         connector.setAttribute("keystoreFile", FileUtil.getAbsoluteFilename(endpoint.getKeyStorePath()));
      }

      if (endpoint.getKeyStorePassword() != null) {
         connector.setAttribute("keystorePass", endpoint.getKeyStorePassword());
      }

      if (endpoint.getKeyPassword() != null) {
         connector.setAttribute("keyPass", endpoint.getKeyPassword());
      }

      if (endpoint.getTrustStorePath() != null) {
         connector.setAttribute("truststoreFile", FileUtil.getAbsoluteFilename(endpoint.getTrustStorePath()));
      }

      if (endpoint.getTrustStorePassword() != null) {
         connector.setAttribute("truststorePass", endpoint.getTrustStorePassword());
      }

      if (endpoint.getTrustStorePath() == null && endpoint.getTrustStorePassword() == null) {
         connector.setProperty("truststoreFile", (String)connector.getProperty("keystoreFile"));
         connector.setProperty("truststorePass", (String)connector.getProperty("keystorePass"));
         connector.setProperty("truststoreType", (String)connector.getProperty("keystoreType"));
      }

      if (endpoint.getNeedClientAuth()) {
         connector.setAttribute("clientAuth", "true");
      } else if (endpoint.getWantClientAuth()) {
         connector.setAttribute("clientAuth", "want");
      } else {
         connector.setAttribute("clientAuth", "false");
      }

      String[] cipherSuites = this.getEnabledSSLCiphers();
      connector.setProperty("ciphers", StringUtil.join(cipherSuites, ","));
      connector.setProperty("sslEnabledProtocols", endpoint.getEnabledProtocols());
   }

   private void createHandler() throws ServletException {
      String baseDir = null;
      if (this._staticContentBasePath != null) {
         baseDir = this._staticContentBasePath;
      } else {
         baseDir = (new File(".")).getAbsolutePath();
      }

      this._context = this._server.addContext("/", baseDir);
      this.registerMimeMappings();
      this._context.setParentClassLoader(this.getClass().getClassLoader());
      if (this._services.length == 0) {
         throw new IllegalStateException("There are no services configured");
      } else {
         this.addServices();
         this.addFilters();
      }
   }

   private void registerMimeMappings() {
      try {
         Context dummyContext = this._server.addContext("/dummyContext", ".");
         Tomcat.initWebappDefaults(dummyContext);
         String[] mimeMappings = dummyContext.findMimeMappings();
         String[] arr$ = mimeMappings;
         int len$ = mimeMappings.length;

         for(int i$ = 0; i$ < len$; ++i$) {
            String mimeMapping = arr$[i$];
            this._context.addMimeMapping(mimeMapping, dummyContext.findMimeMapping(mimeMapping));
         }

         dummyContext.stop();
         dummyContext.destroy();
      } catch (LifecycleException var7) {
         _logger.error((String)var7.getMessage(), (Throwable)var7);
      }

   }

   private void addServices() {
      int servletNo = 0;
      Service[] arr$ = this._services;
      int len$ = arr$.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         Service srv = arr$[i$];
         String servletName = "servlet " + servletNo++;
         Wrapper holder = Tomcat.addServlet(this._context, servletName, srv.getServlet());
         if (this._asyncTimeout != -1000L) {
            holder.addInitParameter("asyncTimeout", String.valueOf(this._asyncTimeout));
         }

         if (srv.getInitParameters() != null) {
            Iterator i1$ = srv.getInitParameters().entrySet().iterator();

            while(i1$.hasNext()) {
               Entry<String, String> initParam = (Entry)i1$.next();
               holder.addInitParameter((String)initParam.getKey(), (String)initParam.getValue());
            }
         }

         String path = srv.getPath();
         this._context.addServletMapping(path, servletName);
         if (path.indexOf(42) < 0 && !path.endsWith("/")) {
            String trailingSlashPath = path + "/";
            this._context.addServletMapping(trailingSlashPath, servletName);
         }

         holder.setAsyncSupported(true);
         HttpConstraintElement dc = new HttpConstraintElement(resolveDataConstraint(srv.getTransportGuarantee()), new String[0]);
         SecurityConstraint[] securityConstraints = SecurityConstraint.createConstraints(new ServletSecurityElement(dc), path);
         SecurityConstraint[] arr1$ = securityConstraints;
         int len1$ = securityConstraints.length;

         for(int i1$ = 0; i1$ < len1$; ++i1$) {
            SecurityConstraint securityConstraint = arr1$[i1$];
            this._context.addConstraint(securityConstraint);
         }

         holder.setLoadOnStartup(0);
      }

   }

   private void addFilters() {
      int filterNo = 0;
      Filter[] arr$ = this._filters;
      int len$ = arr$.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         Filter flt = arr$[i$];
         FilterDef filterDef = new FilterDef();
         String filterName = "filter " + filterNo++;
         filterDef.setFilterName(filterName);
         filterDef.setFilter(flt.getFilter());
         if (flt.getInitParameters() != null) {
            Iterator i1$ = flt.getInitParameters().entrySet().iterator();

            while(i1$.hasNext()) {
               Entry<String, String> entry = (Entry)i1$.next();
               filterDef.addInitParameter((String)entry.getKey(), (String)entry.getValue());
            }
         }

         this._context.addFilterDef(filterDef);
         FilterMap filterMap = new FilterMap();
         filterMap.setFilterName(filterName);
         filterMap.addURLPattern(flt.getPath());
         Filter.Dispatcher[] arr1$ = flt.getDispatchers();
         int len1$ = arr1$.length;

         for(int i1$ = 0; i1$ < len1$; ++i1$) {
            Filter.Dispatcher t = arr1$[i1$];
            filterMap.setDispatcher(t.name());
         }

         this._context.addFilterMap(filterMap);
      }

   }

   private static TransportGuarantee resolveDataConstraint(Service.TransportGuarantee tg) {
      switch(tg) {
      case NONE:
         return TransportGuarantee.NONE;
      case INTEGRAL:
         return TransportGuarantee.CONFIDENTIAL;
      case CONFIDENTIAL:
         return TransportGuarantee.CONFIDENTIAL;
      default:
         throw new InternalException("Unknown transport guarantee " + tg);
      }
   }

   public void stop() throws Exception {
      this.shutdown();
      if (_logger.isInfoEnabled()) {
         _logger.info("Stopping server.");
      }

      if (this._server.getServer() != null && this._server.getServer().getState() != LifecycleState.DESTROYED) {
         if (this._server.getServer().getState() != LifecycleState.STOPPED) {
            this._server.getServer().stop();
         }

         this._server.getServer().destroy();
      }

   }

   public void join() throws Exception {
      this._server.getServer().await();
   }

   public Tomcat getServer() {
      return this._server;
   }

   public Context getContext() {
      return this._context;
   }

   protected Service prepareDefaultServlet(StaticContentService staticSrv) {
      Map<String, String> initParams = new HashMap();
      File staticContentBase = new File(staticSrv.getContentBasePath());
      this._staticContentBasePath = staticContentBase.getAbsolutePath();
      initParams.put("listings", String.valueOf(staticSrv.getDirListing()));
      Service converted = new ServiceImpl();
      converted.setServlet(new DefaultServlet());
      converted.setInitParameters(initParams);
      converted.setPath(staticSrv.getPath());
      converted.setTransportGuarantee(staticSrv.getTransportGuarantee());
      return converted;
   }
}

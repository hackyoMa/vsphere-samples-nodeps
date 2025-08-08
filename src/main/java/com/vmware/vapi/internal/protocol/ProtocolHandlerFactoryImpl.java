package com.vmware.vapi.internal.protocol;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.protocol.ProtocolHandler;
import com.vmware.vapi.protocol.ProtocolHandlerFactory;
import com.vmware.vapi.protocol.server.msg.json.JsonServerConnection;
import com.vmware.vapi.protocol.server.rpc.http.Endpoint;
import com.vmware.vapi.protocol.server.rpc.http.Server;
import com.vmware.vapi.protocol.server.rpc.http.Service;
import com.vmware.vapi.protocol.server.rpc.http.impl.HttpEndpoint;
import com.vmware.vapi.protocol.server.rpc.http.impl.HttpServer;
import com.vmware.vapi.protocol.server.rpc.http.impl.HttpStreamingServlet;
import com.vmware.vapi.protocol.server.rpc.http.impl.HttpsEndpoint;
import com.vmware.vapi.protocol.server.rpc.http.impl.MediaTypeResolverImpl;
import com.vmware.vapi.protocol.server.rpc.http.impl.ServiceImpl;
import com.vmware.vapi.protocol.server.rpc.http.impl.TcServer;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.servlet.Servlet;
import org.apache.catalina.Executor;
import org.apache.catalina.core.StandardThreadExecutor;
import org.apache.commons.lang.Validate;

public class ProtocolHandlerFactoryImpl implements ProtocolHandlerFactory {
   public ProtocolHandler getProtocolHandler(String type, String args, String secureArgs, String keystore, String keystorePassword, String keyPassword, ApiProvider provider) {
      return type.equals(ProtocolHandlerFactoryImpl.Protocol.http.toString()) ? createHttpHandler(args, secureArgs, ProtocolHandlerFactoryImpl.ClientAuthentication.nothing.value, new ProtocolHandlerFactory.KeyStoreConfig(keystore, keystorePassword, keyPassword), (ProtocolHandlerFactory.TrustStoreConfig)null, provider) : null;
   }

   public ProtocolHandler getProtocolHandler(String type, String args, String secureArgs, String clientAuth, ProtocolHandlerFactory.KeyStoreConfig keystoreConfig, ProtocolHandlerFactory.TrustStoreConfig truststoreConfig, ApiProvider provider) {
      return type.equals(ProtocolHandlerFactoryImpl.Protocol.http.toString()) ? createHttpHandler(args, secureArgs, clientAuth, keystoreConfig, truststoreConfig, provider) : null;
   }

   private static ProtocolHandler createHttpHandler(String httpUri, String httpsUri, String clientAuth, ProtocolHandlerFactory.KeyStoreConfig keystoreConfig, ProtocolHandlerFactory.TrustStoreConfig truststoreConfig, ApiProvider provider) {
      Server server = createHttpServer();
      Servlet servlet = createServlet(provider);
      List<Endpoint> endpoints = new ArrayList();
      List<Service> services = new ArrayList();
      URL httpsUrl;
      if (httpUri != null) {
         httpsUrl = parseUrl(httpUri);
         endpoints.add(createHttpEndpoint(httpsUrl));
         services.add(createService(httpsUrl, servlet));
      }

      if (httpsUri != null) {
         Validate.notNull(keystoreConfig);
         Validate.notNull(keystoreConfig.getPath());
         httpsUrl = parseUrl(httpsUri);
         endpoints.add(createHttpsEndpoint(httpsUrl, keystoreConfig, truststoreConfig, clientAuth));
         services.add(createService(httpsUrl, servlet));
      }

      server.setEndpoints((Endpoint[])endpoints.toArray(new Endpoint[endpoints.size()]));
      server.setServices((Service[])services.toArray(new Service[services.size()]));
      return new HttpServer(server);
   }

   private static Servlet createServlet(ApiProvider provider) {
      return new HttpStreamingServlet(MediaTypeResolverImpl.newJsonResolver(new JsonServerConnection(provider, Collections.emptyList())));
   }

   private static Server createHttpServer() {
      TcServer server = new TcServer();
      server.setThreadPool(createThreadPool());
      return server;
   }

   private static Executor createThreadPool() {
      StandardThreadExecutor threadPool = new StandardThreadExecutor();
      threadPool.setName("HttpThreadPool");
      threadPool.setNamePrefix("Test-vAPI-tcserver-");
      threadPool.setMinSpareThreads(10);
      threadPool.setMaxThreads(300);
      threadPool.setMaxIdleTime(60000);
      threadPool.setMaxQueueSize(50);
      threadPool.setPrestartminSpareThreads(true);
      threadPool.setDaemon(false);
      return threadPool;
   }

   private static Service createService(URL url, Servlet servlet) {
      ServiceImpl service = new ServiceImpl();
      service.setPath(url.getPath());
      service.setServlet(servlet);
      return service;
   }

   private static HttpEndpoint createHttpEndpoint(URL url) {
      HttpEndpoint endpoint = new HttpEndpoint(url.getPort());
      endpoint.setMaxIdleTime(200000);
      return endpoint;
   }

   private static HttpsEndpoint createHttpsEndpoint(URL url, ProtocolHandlerFactory.KeyStoreConfig keystoreConfig) {
      HttpsEndpoint endpoint = new HttpsEndpoint(url.getPort());
      if (keystoreConfig != null) {
         endpoint.setKeyStorePath(keystoreConfig.getPath());
         endpoint.setKeyStorePassword(keystoreConfig.getPassword());
         endpoint.setKeyPassword(keystoreConfig.getKeyPassword());
      }

      endpoint.setKeyStoreType("jks");
      endpoint.setMaxIdleTime(200000);
      return endpoint;
   }

   private static HttpsEndpoint createHttpsEndpoint(URL url, ProtocolHandlerFactory.KeyStoreConfig keystoreConfig, ProtocolHandlerFactory.TrustStoreConfig truststoreConfig, String clientAuth) {
      HttpsEndpoint endpoint = createHttpsEndpoint(url, keystoreConfig);
      if (truststoreConfig != null) {
         endpoint.setTrustStorePath(truststoreConfig.getPath());
         endpoint.setTrustStorePassword(truststoreConfig.getPassword());
      }

      if (ProtocolHandlerFactoryImpl.ClientAuthentication.need.value.equals(clientAuth)) {
         Validate.notNull(truststoreConfig);
         Validate.notNull(truststoreConfig.getPath());
         endpoint.setNeedClientAuth(true);
      } else if (ProtocolHandlerFactoryImpl.ClientAuthentication.want.value.equals(clientAuth)) {
         endpoint.setWantClientAuth(true);
      }

      return endpoint;
   }

   private static URL parseUrl(String url) {
      try {
         return new URL(url);
      } catch (MalformedURLException var2) {
         throw new IllegalArgumentException("Invalid URL '" + url + "'", var2);
      }
   }

   public ProtocolHandler getInsecureProtocolHandler(String type, String args, ApiProvider provider) {
      return type.equals(ProtocolHandlerFactoryImpl.Protocol.http.toString()) ? createHttpHandler(args, (String)null, (String)null, (ProtocolHandlerFactory.KeyStoreConfig)null, (ProtocolHandlerFactory.TrustStoreConfig)null, provider) : null;
   }

   public static enum ClientAuthentication {
      need("true"),
      want("want"),
      nothing("false");

      String value;

      private ClientAuthentication(String value) {
         this.value = value;
      }
   }

   public static enum Protocol {
      http;
   }
}

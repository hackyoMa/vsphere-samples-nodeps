package com.vmware.vapi.protocol;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.ApiProviderStub;
import com.vmware.vapi.core.ApiProviderStubImpl;
import com.vmware.vapi.internal.protocol.ExecutorApiProvider;
import com.vmware.vapi.internal.protocol.client.msg.json.JsonApiProvider;
import com.vmware.vapi.internal.protocol.client.rpc.CorrelatingClient;
import com.vmware.vapi.internal.protocol.client.rpc.http.ApacheHttpAsyncClientTransport;
import com.vmware.vapi.internal.protocol.client.rpc.http.HttpClient;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.KeyStore;
import org.apache.commons.lang.Validate;

public class JsonProtocolConnectionFactory implements ProtocolConnectionFactory {
   private static int DEFAULT_HTTPS_PORT = 443;
   private static int DEFAULT_HTTP_PORT = 80;

   public ProtocolConnection getConnection(String type, String args, KeyStore trustStore) {
      if (type.equals(JsonProtocolConnectionFactory.Protocol.http.toString())) {
         HttpConfiguration.SslConfiguration sslConfig = (new HttpConfiguration.SslConfiguration.Builder(trustStore)).getConfig();
         return this.getHttpConnection(args, (ClientConfiguration)null, (new HttpConfiguration.Builder()).setSslConfiguration(sslConfig).getConfig());
      } else {
         return null;
      }
   }

   public ProtocolConnection getHttpConnection(String uri, ClientConfiguration clientConfig, HttpConfiguration httpConfig) {
      CorrelatingClient transport = this.createCorrelatingClient(uri, clientConfig, httpConfig);
      ApiProvider provider = new JsonApiProvider(transport, clientConfig);
      if (clientConfig != null && clientConfig.getExecutor() != null) {
         provider = new ExecutorApiProvider((ApiProvider)provider, clientConfig.getExecutor());
      }

      return new JsonProtocolConnectionFactory.ProtocolConnectionImpl(transport, (ApiProvider)provider);
   }

   public ProtocolConnection getInsecureConnection(String type, String args) {
      return type.equals(JsonProtocolConnectionFactory.Protocol.http.toString()) ? this.getHttpConnection(args, (ClientConfiguration)null, (HttpConfiguration)null) : null;
   }

   private static String setDefaultHTTPConnectionDetails(String uri) {
      Validate.notNull(uri, "URI is required for creating client");

      try {
         URI connUri = new URI(uri);
         if (-1 == connUri.getPort() && connUri.getAuthority() != null && !connUri.getAuthority().contains("_") && !connUri.getAuthority().contains(":")) {
            int port;
            if ("https".equalsIgnoreCase(connUri.getScheme())) {
               port = DEFAULT_HTTPS_PORT;
            } else {
               if (!"http".equalsIgnoreCase(connUri.getScheme())) {
                  throw new IllegalArgumentException("No port specified and no default port found for schema " + connUri.getScheme());
               }

               port = DEFAULT_HTTP_PORT;
            }

            return (new URI(connUri.getScheme(), connUri.getUserInfo(), connUri.getHost(), port, connUri.getPath(), connUri.getQuery(), connUri.getFragment())).toString();
         } else {
            return uri;
         }
      } catch (URISyntaxException var3) {
         throw new IllegalArgumentException("Unable to parse the specified URI " + uri, var3);
      }
   }

   private CorrelatingClient createCorrelatingClient(String uri, ClientConfiguration clientConfig, HttpConfiguration httpConfig) {
      if (httpConfig == null) {
         httpConfig = (new HttpConfiguration.Builder()).getConfig();
      }

      uri = setDefaultHTTPConnectionDetails(uri);
      return this.createHttpTransport(uri, clientConfig, httpConfig);
   }

   protected CorrelatingClient createHttpTransport(String uri, ClientConfiguration clientConfig, HttpConfiguration httpConfig) {
      switch(httpConfig.getLibraryType()) {
      case APACHE_HTTP_CLIENT:
         return new HttpClient(uri, httpConfig);
      case APACHE_HTTP_ASYNC_CLIENT:
         return new ApacheHttpAsyncClientTransport(uri, httpConfig, clientConfig != null ? clientConfig.getExecutor() : null);
      default:
         throw new IllegalArgumentException("Unsupported library type " + httpConfig.getLibraryType());
      }
   }

   private static final class ProtocolConnectionImpl implements ProtocolConnection {
      private final CorrelatingClient transport;
      private final ApiProvider provider;

      private ProtocolConnectionImpl(CorrelatingClient transport, ApiProvider provider) {
         Validate.notNull(transport);
         Validate.notNull(provider);
         this.transport = transport;
         this.provider = provider;
      }

      public void disconnect() {
         this.transport.close();
      }

      public ApiProvider getApiProvider() {
         return this.provider;
      }

      public ApiProviderStub getApiProviderStub() {
         return new ApiProviderStubImpl(this.getApiProvider());
      }

      // $FF: synthetic method
      ProtocolConnectionImpl(CorrelatingClient x0, ApiProvider x1, Object x2) {
         this(x0, x1);
      }
   }

   public static enum Protocol {
      http;
   }
}

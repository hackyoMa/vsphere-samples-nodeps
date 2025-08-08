package com.vmware.vapi.internal.client;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.StubConfiguration;
import com.vmware.vapi.bindings.StubConfigurationBase;
import com.vmware.vapi.bindings.StubFactory;
import com.vmware.vapi.client.ApiClient;
import com.vmware.vapi.client.Configuration;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.internal.protocol.client.rpc.http.ApacheBioHttpClientBuilder;
import com.vmware.vapi.protocol.HttpConfiguration;
import java.io.IOException;
import org.apache.commons.lang.Validate;
import org.apache.http.impl.client.CloseableHttpClient;

public final class ApiClientImpl implements ApiClient {
   private final Configuration config;
   private final String url;
   private final Protocol protocol;
   private final StubConfigurationBase stubConfig;
   private CloseableHttpClient bioHttpClient;
   private final ApiProvider apiProvider;

   public ApiClientImpl(String url, Protocol protocol, Configuration config) {
      Validate.notNull(url);
      Validate.notNull(protocol);
      Validate.notNull(config);
      this.url = url;
      this.config = config;
      this.protocol = protocol;
      this.stubConfig = (StubConfigurationBase)config.getProperty("vapi.stub.config", StubConfiguration.class);
      this.prepareSharedTransport(config);
      this.apiProvider = this.prepareSharedApiProvider();
   }

   public <T extends Service> T createStub(Class<T> vapiIface) {
      return this.createStub(vapiIface, (StubConfigurationBase)null);
   }

   public <T extends Service> T createStub(Class<T> vapiIface, StubConfigurationBase stubConfiguration) {
      StubConfigurationBase effectiveStubConfig = stubConfiguration != null ? stubConfiguration : this.stubConfig;
      StubFactory stubFactory = new StubFactory(this.findRestApiProvider(vapiIface), this.protocol.getTypeConverter(effectiveStubConfig));
      return stubFactory.createStub(vapiIface, effectiveStubConfig);
   }

   public void close() throws IOException {
      if (this.bioHttpClient != null) {
         this.bioHttpClient.close();
      }

   }

   final ApiProvider prepareSharedApiProvider() {
      return this.protocol.getApiProviderCardinality() == Protocol.ApiProviderCardinality.SINGLE ? this.buildApiProvider((Class)null) : null;
   }

   final void prepareSharedTransport(Configuration config) {
      HttpConfiguration httpConfig = (HttpConfiguration)config.getProperty("http.client.config", HttpConfiguration.class);
      if (httpConfig == null) {
         httpConfig = (new HttpConfiguration.Builder()).getConfig();
      }

      switch(httpConfig.getLibraryType()) {
      case APACHE_HTTP_ASYNC_CLIENT:
         throw new RuntimeException();
      case APACHE_HTTP_CLIENT:
         this.bioHttpClient = (new ApacheBioHttpClientBuilder()).buildAndConfigure(httpConfig);
         break;
      default:
         assert false;
      }

   }

   ApiProvider findRestApiProvider(Class<? extends Service> vapiIface) {
      return this.apiProvider != null ? this.apiProvider : this.buildApiProvider(vapiIface);
   }

   ApiProvider buildApiProvider(Class<? extends Service> vapiIface) {
      Configuration.Builder enhancedConfig = new Configuration.Builder(this.config);
      if (this.bioHttpClient != null) {
         enhancedConfig.register("apache.bio.http.client", this.bioHttpClient);
      }

      if (vapiIface != null) {
         enhancedConfig.register("vapi.interface", vapiIface);
      }

      return this.protocol.getProtocolConnection(this.url, enhancedConfig.build()).getApiProvider();
   }
}

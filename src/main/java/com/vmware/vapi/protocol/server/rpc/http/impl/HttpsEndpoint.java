package com.vmware.vapi.protocol.server.rpc.http.impl;

import com.vmware.vapi.protocol.server.rpc.http.Endpoint;
import com.vmware.vapi.protocol.server.rpc.http.SslEndpoint;
import java.io.IOException;
import org.apache.commons.lang.Validate;
import org.springframework.core.io.Resource;

public class HttpsEndpoint extends HttpEndpoint implements SslEndpoint {
   private String _keyStorePath;
   private String _keyStorePassword;
   private String _keyPassword;
   private String _keyStoreType;
   private String _trustStorePath;
   private String _trustStorePassword;
   private boolean _needClientAuth;
   private boolean _wantClientAuth;
   private String _enabledProtocols;

   public HttpsEndpoint(String host, int port) {
      super(host, port, Endpoint.Protocol.HTTPS);
      this._host = host;
      this._port = port;
      this._needClientAuth = false;
      this._wantClientAuth = false;
      this._enabledProtocols = "TLSv1,TLSv1.1,TLSv1.2";
   }

   public HttpsEndpoint(int port) {
      this("0.0.0.0", port);
   }

   public void setKeyStoreType(String type) {
      this._keyStoreType = type;
   }

   public void setKeyStorePath(String keyStorePath) {
      this._keyStorePath = keyStorePath;
   }

   public void setKeyStoreResource(Resource keystore) throws IOException {
      Validate.notNull(keystore);
      this._keyStorePath = keystore.getFile().getAbsolutePath();
   }

   public void setKeyStorePassword(String keyStorePassword) {
      this._keyStorePassword = keyStorePassword;
   }

   public void setKeyPassword(String keyPassword) {
      this._keyPassword = keyPassword;
   }

   public void setTrustStorePath(String trustStorePath) {
      this._trustStorePath = trustStorePath;
   }

   public void setTrustStorePassword(String trustStorePassword) {
      this._trustStorePassword = trustStorePassword;
   }

   public String getKeyStorePath() {
      return this._keyStorePath;
   }

   public String getKeyStorePassword() {
      return this._keyStorePassword;
   }

   public String getKeyPassword() {
      return this._keyPassword;
   }

   public String getKeyAlias() {
      return "jetty";
   }

   public String getTrustStorePath() {
      return this._trustStorePath;
   }

   public String getTrustStorePassword() {
      return this._trustStorePassword;
   }

   public void setNeedClientAuth(boolean needed) {
      this._needClientAuth = needed;
   }

   public boolean getNeedClientAuth() {
      return this._needClientAuth;
   }

   public boolean getWantClientAuth() {
      return this._wantClientAuth;
   }

   public void setWantClientAuth(boolean wanted) {
      this._wantClientAuth = wanted;
   }

   public String getKeyStoreType() {
      return this._keyStoreType;
   }

   public void setEnabledProtocols(String enabledProtocols) {
      Validate.notEmpty(enabledProtocols);
      this._enabledProtocols = enabledProtocols;
   }

   public String getEnabledProtocols() {
      return this._enabledProtocols;
   }
}

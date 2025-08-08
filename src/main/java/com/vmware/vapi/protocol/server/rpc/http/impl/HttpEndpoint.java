package com.vmware.vapi.protocol.server.rpc.http.impl;

import com.vmware.vapi.protocol.server.rpc.http.Endpoint;

public class HttpEndpoint implements Endpoint {
   protected String _host;
   protected int _port;
   protected Endpoint.Protocol _protocol;
   protected int _numAcceptors;
   protected int _acceptQueueSize;
   protected int _maxIdleTime;
   protected Endpoint.EndpointType _type;

   public HttpEndpoint(String host, int port, Endpoint.Protocol protocol) {
      this._type = Endpoint.EndpointType.BLOCKING;
      this._host = host;
      this._port = port;
      this._protocol = protocol;
      this._numAcceptors = 1;
      this._acceptQueueSize = 0;
      this._maxIdleTime = 200000;
   }

   public HttpEndpoint(int port) {
      this("0.0.0.0", port, Endpoint.Protocol.HTTP);
   }

   public HttpEndpoint(String host, int port) {
      this(host, port, Endpoint.Protocol.HTTP);
   }

   public int getPort() {
      return this._port;
   }

   public String getHost() {
      return this._host;
   }

   public Endpoint.Protocol getProtocol() {
      return this._protocol;
   }

   public String toString() {
      return this._protocol.toString() + ":" + this._host + ":" + Integer.toString(this._port);
   }

   public int getAcceptQueueSize() {
      return this._acceptQueueSize;
   }

   public int getNumAcceptors() {
      return this._numAcceptors;
   }

   public void setAcceptQueueSize(int acceptQueueSize) {
      this._acceptQueueSize = acceptQueueSize;
   }

   public void setNumAcceptors(int acceptors) {
      this._numAcceptors = acceptors;
   }

   public int getMaxIdleTime() {
      return this._maxIdleTime;
   }

   public void setMaxIdleTime(int maxIdleTime) {
      this._maxIdleTime = maxIdleTime;
   }

   public Endpoint.EndpointType getEndpointType() {
      return this._type;
   }

   public void setEndpointType(Endpoint.EndpointType type) {
      this._type = type;
   }
}

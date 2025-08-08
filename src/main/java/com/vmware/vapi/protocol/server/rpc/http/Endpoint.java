package com.vmware.vapi.protocol.server.rpc.http;

public interface Endpoint {
   int getPort();

   String getHost();

   Endpoint.Protocol getProtocol();

   int getNumAcceptors();

   void setNumAcceptors(int var1);

   int getAcceptQueueSize();

   void setAcceptQueueSize(int var1);

   void setMaxIdleTime(int var1);

   int getMaxIdleTime();

   void setEndpointType(Endpoint.EndpointType var1);

   Endpoint.EndpointType getEndpointType();

   public static enum EndpointType {
      BLOCKING,
      NON_BLOCKING_NIO;
   }

   public static enum Protocol {
      HTTP,
      HTTPS;
   }
}

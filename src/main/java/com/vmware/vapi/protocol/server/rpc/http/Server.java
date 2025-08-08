package com.vmware.vapi.protocol.server.rpc.http;

public interface Server {
   void setEndpoints(Endpoint[] var1);

   void setServices(Service[] var1);

   void setFilters(Filter[] var1);

   void setServerConfigurator(ServerConfigurator var1);

   void start() throws Exception;

   void stop() throws Exception;

   void join() throws Exception;
}

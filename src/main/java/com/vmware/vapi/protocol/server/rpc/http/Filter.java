package com.vmware.vapi.protocol.server.rpc.http;

import java.util.Map;

public interface Filter {
   Filter.Dispatcher[] getDispatchers();

   void setDispatchers(Filter.Dispatcher[] var1);

   String getPath();

   void setPath(String var1);

   javax.servlet.Filter getFilter();

   void setFilter(javax.servlet.Filter var1);

   Map<String, String> getInitParameters();

   void setInitParameters(Map<String, String> var1);

   public static enum Dispatcher {
      REQUEST,
      FORWARD,
      INCLUDE;
   }
}

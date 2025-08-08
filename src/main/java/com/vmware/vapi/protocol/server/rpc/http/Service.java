package com.vmware.vapi.protocol.server.rpc.http;

import java.util.Map;
import javax.servlet.Servlet;

public interface Service {
   String getPath();

   void setPath(String var1);

   Servlet getServlet();

   void setServlet(Servlet var1);

   Map<String, String> getInitParameters();

   void setInitParameters(Map<String, String> var1);

   void setTransportGuarantee(Service.TransportGuarantee var1);

   Service.TransportGuarantee getTransportGuarantee();

   public static enum TransportGuarantee {
      NONE,
      INTEGRAL,
      CONFIDENTIAL;
   }
}

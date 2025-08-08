package com.vmware.vapi.protocol.server.rpc.http.impl;

import com.vmware.vapi.protocol.server.rpc.http.Service;
import java.util.Map;
import javax.servlet.Servlet;

public class ServiceImpl implements Service {
   private String _path;
   private Servlet _servlet;
   private Map<String, String> _params;
   private Service.TransportGuarantee _transportGuarantee;

   public ServiceImpl() {
      this._transportGuarantee = Service.TransportGuarantee.NONE;
   }

   public String getPath() {
      return this._path;
   }

   public void setPath(String path) {
      this._path = path;
   }

   public Servlet getServlet() {
      return this._servlet;
   }

   public void setServlet(Servlet servlet) {
      this._servlet = servlet;
   }

   public Map<String, String> getInitParameters() {
      return this._params;
   }

   public void setInitParameters(Map<String, String> params) {
      this._params = params;
   }

   public Service.TransportGuarantee getTransportGuarantee() {
      return this._transportGuarantee;
   }

   public void setTransportGuarantee(Service.TransportGuarantee guarantee) {
      this._transportGuarantee = guarantee;
   }
}

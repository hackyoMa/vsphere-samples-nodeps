package com.vmware.vsphereautomation.lookup;

import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import javax.xml.ws.WebEndpoint;
import javax.xml.ws.WebServiceClient;
import javax.xml.ws.WebServiceException;
import javax.xml.ws.WebServiceFeature;

@WebServiceClient(
   name = "LsService",
   targetNamespace = "urn:lookupService",
   wsdlLocation = "/lookupservice.wsdl"
)
public class LsService extends Service {
   private static final URL LSSERVICE_WSDL_LOCATION = LsService.class.getResource("/lookupservice.wsdl");
   private static final WebServiceException LSSERVICE_EXCEPTION;
   private static final QName LSSERVICE_QNAME = new QName("urn:lookupService", "LsService");

   public LsService() {
      super(__getWsdlLocation(), LSSERVICE_QNAME);
   }

   public LsService(WebServiceFeature... var1) {
      super(__getWsdlLocation(), LSSERVICE_QNAME, var1);
   }

   public LsService(URL var1) {
      super(var1, LSSERVICE_QNAME);
   }

   public LsService(URL var1, WebServiceFeature... var2) {
      super(var1, LSSERVICE_QNAME, var2);
   }

   public LsService(URL var1, QName var2) {
      super(var1, var2);
   }

   public LsService(URL var1, QName var2, WebServiceFeature... var3) {
      super(var1, var2, var3);
   }

   @WebEndpoint(
      name = "LsPort"
   )
   public LsPortType getLsPort() {
      return (LsPortType)super.getPort(new QName("urn:lookupService", "LsPort"), LsPortType.class);
   }

   @WebEndpoint(
      name = "LsPort"
   )
   public LsPortType getLsPort(WebServiceFeature... var1) {
      return (LsPortType)super.getPort(new QName("urn:lookupService", "LsPort"), LsPortType.class, var1);
   }

   private static URL __getWsdlLocation() {
      if (LSSERVICE_EXCEPTION != null) {
         throw LSSERVICE_EXCEPTION;
      } else {
         return LSSERVICE_WSDL_LOCATION;
      }
   }

   static {
      WebServiceException var0 = null;
      if (LSSERVICE_WSDL_LOCATION == null) {
         var0 = new WebServiceException("Cannot find '/lookupservice.wsdl' wsdl. Place the resource correctly in the classpath.");
      }

      LSSERVICE_EXCEPTION = var0;
   }
}

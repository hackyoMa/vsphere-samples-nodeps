package com.vmware.vim25;

import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import javax.xml.ws.WebEndpoint;
import javax.xml.ws.WebServiceClient;
import javax.xml.ws.WebServiceException;
import javax.xml.ws.WebServiceFeature;

@WebServiceClient(
   name = "VimService",
   targetNamespace = "urn:vim25Service",
   wsdlLocation = "vimService.wsdl"
)
public class VimService extends Service {
   private static final URL VIMSERVICE_WSDL_LOCATION = VimService.class.getResource("vimService.wsdl");
   private static final WebServiceException VIMSERVICE_EXCEPTION;
   private static final QName VIMSERVICE_QNAME = new QName("urn:vim25Service", "VimService");

   public VimService() {
      super(__getWsdlLocation(), VIMSERVICE_QNAME);
   }

   public VimService(WebServiceFeature... var1) {
      super(__getWsdlLocation(), VIMSERVICE_QNAME, var1);
   }

   public VimService(URL var1) {
      super(var1, VIMSERVICE_QNAME);
   }

   public VimService(URL var1, WebServiceFeature... var2) {
      super(var1, VIMSERVICE_QNAME, var2);
   }

   public VimService(URL var1, QName var2) {
      super(var1, var2);
   }

   public VimService(URL var1, QName var2, WebServiceFeature... var3) {
      super(var1, var2, var3);
   }

   @WebEndpoint(
      name = "VimPort"
   )
   public VimPortType getVimPort() {
      return (VimPortType)super.getPort(new QName("urn:vim25Service", "VimPort"), VimPortType.class);
   }

   @WebEndpoint(
      name = "VimPort"
   )
   public VimPortType getVimPort(WebServiceFeature... var1) {
      return (VimPortType)super.getPort(new QName("urn:vim25Service", "VimPort"), VimPortType.class, var1);
   }

   private static URL __getWsdlLocation() {
      if (VIMSERVICE_EXCEPTION != null) {
         throw VIMSERVICE_EXCEPTION;
      } else {
         return VIMSERVICE_WSDL_LOCATION;
      }
   }

   static {
      WebServiceException var0 = null;
      if (VIMSERVICE_WSDL_LOCATION == null) {
         var0 = new WebServiceException("Cannot find 'vimService.wsdl' wsdl. Place the resource correctly in the classpath.");
      }

      VIMSERVICE_EXCEPTION = var0;
   }
}

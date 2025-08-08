package com.rsa.names._2009._12.product.riat.wsdl;

import java.net.MalformedURLException;
import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import javax.xml.ws.WebEndpoint;
import javax.xml.ws.WebServiceClient;
import javax.xml.ws.WebServiceException;
import javax.xml.ws.WebServiceFeature;

@WebServiceClient(
   name = "STSService",
   targetNamespace = "http://www.rsa.com/names/2009/12/product/riat/wsdl",
   wsdlLocation = "file:/D:/build/ob/bora-8178028/bora/build/sdk/ssoclient/wsdl/STSService.wsdl"
)
public class STSService extends Service {
   private static final URL STSSERVICE_WSDL_LOCATION;
   private static final WebServiceException STSSERVICE_EXCEPTION;
   private static final QName STSSERVICE_QNAME = new QName("http://www.rsa.com/names/2009/12/product/riat/wsdl", "STSService");

   public STSService() {
      super(__getWsdlLocation(), STSSERVICE_QNAME);
   }

   public STSService(WebServiceFeature... var1) {
      super(__getWsdlLocation(), STSSERVICE_QNAME, var1);
   }

   public STSService(URL var1) {
      super(var1, STSSERVICE_QNAME);
   }

   public STSService(URL var1, WebServiceFeature... var2) {
      super(var1, STSSERVICE_QNAME, var2);
   }

   public STSService(URL var1, QName var2) {
      super(var1, var2);
   }

   public STSService(URL var1, QName var2, WebServiceFeature... var3) {
      super(var1, var2, var3);
   }

   @WebEndpoint(
      name = "STSService_Port"
   )
   public STSServicePortType getSTSServicePort() {
      return (STSServicePortType)super.getPort(new QName("http://www.rsa.com/names/2009/12/product/riat/wsdl", "STSService_Port"), STSServicePortType.class);
   }

   @WebEndpoint(
      name = "STSService_Port"
   )
   public STSServicePortType getSTSServicePort(WebServiceFeature... var1) {
      return (STSServicePortType)super.getPort(new QName("http://www.rsa.com/names/2009/12/product/riat/wsdl", "STSService_Port"), STSServicePortType.class, var1);
   }

   private static URL __getWsdlLocation() {
      if (STSSERVICE_EXCEPTION != null) {
         throw STSSERVICE_EXCEPTION;
      } else {
         return STSSERVICE_WSDL_LOCATION;
      }
   }

   static {
      URL var0 = null;
      WebServiceException var1 = null;

      try {
         var0 = new URL(STSService.class.getResource(STSService.class.getSimpleName() + ".class"), "STSService.wsdl");
      } catch (MalformedURLException var3) {
         var1 = new WebServiceException(var3);
      }

      STSSERVICE_WSDL_LOCATION = var0;
      STSSERVICE_EXCEPTION = var1;
   }
}

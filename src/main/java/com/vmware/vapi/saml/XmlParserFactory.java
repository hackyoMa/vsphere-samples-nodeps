package com.vmware.vapi.saml;

import com.vmware.vapi.internal.saml.SecureXmlParserFactory;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.ParserConfigurationException;

public interface XmlParserFactory {
   DocumentBuilder newDocumentBuilder() throws ParserConfigurationException;

   public static class Factory {
      public static XmlParserFactory createSecureXmlParserFactory() {
         return new SecureXmlParserFactory();
      }
   }
}

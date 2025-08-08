package vmware.samples.sso.soaphandlers;

import java.io.IOException;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPHeader;
import javax.xml.ws.handler.soap.SOAPMessageContext;
import org.oasis_open.docs.wss._2004._01.oasis_200401_wss_wssecurity_secext_1_0.ObjectFactory;
import org.oasis_open.docs.wss._2004._01.oasis_200401_wss_wssecurity_secext_1_0.SecurityHeaderType;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class WssHelper {
   static final ObjectFactory wsseObjFactory = new ObjectFactory();

   public static String getNodeProperty(Node node, String propertyName) {
      return node.getAttributes().getNamedItem(propertyName).getNodeValue();
   }

   public static Node getSecurityElement(SOAPHeader header) {
      NodeList targetElement = header.getElementsByTagNameNS("http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd", "Security");
      if (targetElement != null && targetElement.getLength() != 0) {
         if (targetElement.getLength() > 1) {
            throw new RuntimeException("Error inserting Security header into the SOAP message. Too many Security found.");
         } else {
            return targetElement.item(0);
         }
      } else {
         JAXBElement<SecurityHeaderType> value = wsseObjFactory.createSecurity(wsseObjFactory.createSecurityHeaderType());
         Node headerNode = marshallJaxbElement(value).getDocumentElement();
         return header.appendChild(header.getOwnerDocument().importNode(headerNode, true));
      }
   }

   public static SOAPHeader getSOAPHeader(SOAPMessageContext smc) throws SOAPException {
      return smc.getMessage().getSOAPPart().getEnvelope().getHeader() == null ? smc.getMessage().getSOAPPart().getEnvelope().addHeader() : smc.getMessage().getSOAPPart().getEnvelope().getHeader();
   }

   public static boolean isHoKToken(Node token) {
      if (isSamlToken(token)) {
         NodeList elements = ((Element)token).getElementsByTagNameNS("urn:oasis:names:tc:SAML:2.0:assertion", "SubjectConfirmation");
         if (elements.getLength() != 1) {
            throw new IllegalArgumentException("Token provided is not a SAML token");
         } else {
            Node value = elements.item(0).getAttributes().getNamedItem("Method");
            return "urn:oasis:names:tc:SAML:2.0:cm:holder-of-key".equalsIgnoreCase(value.getNodeValue());
         }
      } else {
         throw new RuntimeException("The Node does not represnt a SAML token");
      }
   }

   public static boolean isOutgoingMessage(SOAPMessageContext smc) {
      Boolean outboundProperty = (Boolean)smc.get("javax.xml.ws.handler.message.outbound");
      return outboundProperty;
   }

   public static boolean isSamlToken(Node token) {
      boolean isValid = false;
      isValid = "urn:oasis:names:tc:SAML:2.0:assertion".equalsIgnoreCase(token.getNamespaceURI()) && "assertion".equalsIgnoreCase(token.getLocalName());
      return isValid;
   }

   public static final <T> Document marshallJaxbElement(JAXBElement<T> jaxbElement) {
      DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
      dbf.setNamespaceAware(true);
      Document result = null;

      try {
         JAXBContext jaxbContext = JAXBContext.newInstance("org.oasis_open.docs.ws_sx.ws_trust._200512:org.oasis_open.docs.wss._2004._01.oasis_200401_wss_wssecurity_secext_1_0:org.oasis_open.docs.wss._2004._01.oasis_200401_wss_wssecurity_utility_1_0");
         result = dbf.newDocumentBuilder().newDocument();
         jaxbContext.createMarshaller().marshal(jaxbElement, result);
         return result;
      } catch (JAXBException var4) {
         var4.printStackTrace();
         throw new RuntimeException("Error marshalling JAXB document", var4);
      } catch (ParserConfigurationException var5) {
         var5.printStackTrace();
         throw new RuntimeException("Error marshalling JAXB document", var5);
      }
   }

   public static void printMessage(SOAPMessageContext smc) {
      try {
         System.out.println("*********Message Start********");
         System.out.println("This is a " + ((Boolean)smc.get("javax.xml.ws.handler.message.outbound") ? "Outbound request" : "Inbound response"));
         smc.getMessage().writeTo(System.out);
         System.out.println("*********Message End**********");
      } catch (SOAPException var2) {
         var2.printStackTrace();
         throw new RuntimeException(var2);
      } catch (IOException var3) {
         var3.printStackTrace();
         throw new RuntimeException(var3);
      }
   }

   public static void printToken(Element token) {
      if (isSamlToken(token)) {
         System.out.println("Token details:");
         System.out.println("\tAssertionId = " + getNodeProperty(token, "ID"));
         System.out.println("\tToken type = " + (isHoKToken(token) ? "Holder-Of-Key" : "Bearer"));
         System.out.println("\tIssued On = " + getNodeProperty(token, "IssueInstant"));
      } else {
         System.out.println("Invalid token");
      }

   }
}

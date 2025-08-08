package vmware.samples.sso.soaphandlers;

import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPException;
import javax.xml.ws.handler.soap.SOAPMessageContext;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class SamlTokenExtractionHandler extends SSOHeaderHandler {
   private Node token;

   public boolean handleMessage(SOAPMessageContext smc) {
      if (!WssHelper.isOutgoingMessage(smc)) {
         try {
            SOAPBody responseBody = smc.getMessage().getSOAPBody();
            Node firstChild = responseBody.getFirstChild();
            Node rstNode;
            if (firstChild != null && "RequestSecurityTokenResponseCollection".equalsIgnoreCase(firstChild.getLocalName())) {
               if (firstChild.getFirstChild() != null && "RequestSecurityTokenResponse".equalsIgnoreCase(firstChild.getFirstChild().getLocalName())) {
                  rstNode = firstChild.getFirstChild();
                  if (rstNode.getFirstChild() != null && "RequestedSecurityToken".equalsIgnoreCase(rstNode.getFirstChild().getLocalName())) {
                     Node rstNode1 = rstNode.getFirstChild();
                     if (rstNode1.getFirstChild() != null && "Assertion".equalsIgnoreCase(rstNode1.getFirstChild().getLocalName())) {
                        this.token = rstNode1.getFirstChild();
                     }
                  }
               }
            } else if (firstChild != null && "RequestSecurityTokenResponse".equalsIgnoreCase(firstChild.getLocalName()) && firstChild.getFirstChild() != null && "RequestedSecurityToken".equalsIgnoreCase(firstChild.getFirstChild().getLocalName())) {
               rstNode = firstChild.getFirstChild();
               if (rstNode.getFirstChild() != null && "Assertion".equalsIgnoreCase(rstNode.getFirstChild().getLocalName())) {
                  this.token = rstNode.getFirstChild();
               }
            }
         } catch (SOAPException var6) {
            var6.printStackTrace();
         }
      }

      return true;
   }

   public Element getToken() {
      return (Element)this.token;
   }
}

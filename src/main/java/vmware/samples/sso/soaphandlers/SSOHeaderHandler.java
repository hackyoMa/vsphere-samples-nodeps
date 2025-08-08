package vmware.samples.sso.soaphandlers;

import java.util.Set;
import javax.xml.namespace.QName;
import javax.xml.ws.handler.MessageContext;
import javax.xml.ws.handler.soap.SOAPHandler;
import javax.xml.ws.handler.soap.SOAPMessageContext;

public abstract class SSOHeaderHandler implements SOAPHandler<SOAPMessageContext> {
   public void close(MessageContext arg0) {
   }

   public boolean handleFault(SOAPMessageContext arg0) {
      return false;
   }

   public Set<QName> getHeaders() {
      return null;
   }
}

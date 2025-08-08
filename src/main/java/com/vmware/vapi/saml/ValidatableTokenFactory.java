package com.vmware.vapi.saml;

import com.vmware.vapi.internal.saml.SamlTokenImpl;
import com.vmware.vapi.saml.exception.InvalidTokenException;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import org.w3c.dom.Element;

public final class ValidatableTokenFactory {
   private static final JAXBContext _jaxbContext = createJaxbContext();

   public ValidatableSamlToken parseValidatableToken(Element tokenRoot) throws InvalidTokenException {
      return new SamlTokenImpl(tokenRoot, _jaxbContext);
   }

   public ValidatableSamlTokenEx parseValidatableTokenEx(Element tokenRoot) throws InvalidTokenException {
      return new SamlTokenImpl(tokenRoot, _jaxbContext, true);
   }

   private static JAXBContext createJaxbContext() {
      try {
         return JAXBContext.newInstance("oasis.names.tc.saml._2_0.assertion_");
      } catch (JAXBException var1) {
         throw new IllegalStateException("Cannot initialize JAXBContext.", var1);
      }
   }
}

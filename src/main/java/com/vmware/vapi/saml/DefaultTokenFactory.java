package com.vmware.vapi.saml;

import com.vmware.vapi.internal.saml.SamlTokenImpl;
import com.vmware.vapi.saml.exception.InvalidTokenException;
import java.security.cert.X509Certificate;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import org.w3c.dom.Element;

public final class DefaultTokenFactory implements SamlTokenFactory {
   private static final long DEFAULT_TOKEN_CLOCK_TOLERANCE = 0L;
   private static final JAXBContext _jaxbContext = createJaxbContext();

   public SamlToken parseToken(Element tokenRoot, X509Certificate[] trustedRootCertificates, long clockToleranceSec) throws InvalidTokenException {
      SamlTokenImpl samlTokenImpl = new SamlTokenImpl(tokenRoot, _jaxbContext);
      samlTokenImpl.validate(trustedRootCertificates, clockToleranceSec);
      return samlTokenImpl;
   }

   public SamlToken parseToken(String tokenXml, X509Certificate[] trustedRootCertificates, long clockToleranceSec) throws InvalidTokenException {
      SamlTokenImpl samlTokenImpl = new SamlTokenImpl(tokenXml, _jaxbContext);
      samlTokenImpl.validate(trustedRootCertificates, clockToleranceSec);
      return samlTokenImpl;
   }

   public SamlToken parseToken(String tokenXml, X509Certificate... trustedRootCertificates) throws InvalidTokenException {
      return this.parseToken(tokenXml, trustedRootCertificates, 0L);
   }

   public SamlToken parseToken(Element tokenRoot, X509Certificate... trustedRootCertificates) throws InvalidTokenException {
      return this.parseToken(tokenRoot, trustedRootCertificates, 0L);
   }

   public SamlToken parseToken(Element tokenRoot) throws InvalidTokenException {
      SamlTokenImpl samlTokenImpl = new SamlTokenImpl(tokenRoot, _jaxbContext);
      samlTokenImpl.allowTokenAccess();
      return samlTokenImpl;
   }

   public SamlToken parseToken(String tokenXml) throws InvalidTokenException {
      SamlTokenImpl samlTokenImpl = new SamlTokenImpl(tokenXml, _jaxbContext);
      samlTokenImpl.allowTokenAccess();
      return samlTokenImpl;
   }

   public static SamlToken createToken(String tokenXml, X509Certificate[] trustedRootCertificates, long clockToleranceSec) throws InvalidTokenException {
      SamlTokenImpl samlTokenImpl = new SamlTokenImpl(tokenXml, _jaxbContext);
      samlTokenImpl.validate(trustedRootCertificates, clockToleranceSec);
      return samlTokenImpl;
   }

   public static SamlToken createToken(String tokenXml, X509Certificate... trustedRootCertificates) throws InvalidTokenException {
      return createToken(tokenXml, trustedRootCertificates, 0L);
   }

   public static SamlToken createToken(String tokenXml) throws InvalidTokenException {
      return (new DefaultTokenFactory()).parseToken(tokenXml);
   }

   public static SamlToken createTokenFromDom(Element tokenRoot, X509Certificate[] trustedRootCertificates, long clockToleranceSec) throws InvalidTokenException {
      SamlTokenImpl samlTokenImpl = new SamlTokenImpl(tokenRoot, _jaxbContext);
      samlTokenImpl.validate(trustedRootCertificates, clockToleranceSec);
      return samlTokenImpl;
   }

   public static SamlToken createTokenFromDom(Element tokenRoot, X509Certificate... trustedRootCertificates) throws InvalidTokenException {
      return createTokenFromDom(tokenRoot, trustedRootCertificates, 0L);
   }

   public static SamlToken createTokenFromDom(Element tokenRoot) throws InvalidTokenException {
      return (new DefaultTokenFactory()).parseToken(tokenRoot);
   }

   private static JAXBContext createJaxbContext() {
      try {
         return JAXBContext.newInstance("oasis.names.tc.saml._2_0.assertion_");
      } catch (JAXBException var1) {
         throw new IllegalStateException("Cannot initialize JAXBContext.", var1);
      }
   }
}

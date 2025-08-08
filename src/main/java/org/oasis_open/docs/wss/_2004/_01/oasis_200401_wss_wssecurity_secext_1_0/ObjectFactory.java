package org.oasis_open.docs.wss._2004._01.oasis_200401_wss_wssecurity_secext_1_0;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;

@XmlRegistry
public class ObjectFactory {
   private static final QName _Nonce_QNAME = new QName("http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd", "Nonce");
   private static final QName _Password_QNAME = new QName("http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd", "Password");
   private static final QName _Reference_QNAME = new QName("http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd", "Reference");
   private static final QName _Security_QNAME = new QName("http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd", "Security");
   private static final QName _SecurityTokenReference_QNAME = new QName("http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd", "SecurityTokenReference");
   private static final QName _BinarySecurityToken_QNAME = new QName("http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd", "BinarySecurityToken");
   private static final QName _KeyIdentifier_QNAME = new QName("http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd", "KeyIdentifier");
   private static final QName _TransformationParameters_QNAME = new QName("http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd", "TransformationParameters");
   private static final QName _UsernameToken_QNAME = new QName("http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd", "UsernameToken");

   public SecurityHeaderType createSecurityHeaderType() {
      return new SecurityHeaderType();
   }

   public TransformationParametersType createTransformationParametersType() {
      return new TransformationParametersType();
   }

   public PasswordString createPasswordString() {
      return new PasswordString();
   }

   public SecurityTokenReferenceType createSecurityTokenReferenceType() {
      return new SecurityTokenReferenceType();
   }

   public UsernameTokenType createUsernameTokenType() {
      return new UsernameTokenType();
   }

   public BinarySecurityTokenType createBinarySecurityTokenType() {
      return new BinarySecurityTokenType();
   }

   public ReferenceType createReferenceType() {
      return new ReferenceType();
   }

   public EncodedString createEncodedString() {
      return new EncodedString();
   }

   public KeyIdentifierType createKeyIdentifierType() {
      return new KeyIdentifierType();
   }

   public AttributedString createAttributedString() {
      return new AttributedString();
   }

   @XmlElementDecl(
      namespace = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd",
      name = "Nonce"
   )
   public JAXBElement<EncodedString> createNonce(EncodedString var1) {
      return new JAXBElement(_Nonce_QNAME, EncodedString.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd",
      name = "Password"
   )
   public JAXBElement<PasswordString> createPassword(PasswordString var1) {
      return new JAXBElement(_Password_QNAME, PasswordString.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd",
      name = "Reference"
   )
   public JAXBElement<ReferenceType> createReference(ReferenceType var1) {
      return new JAXBElement(_Reference_QNAME, ReferenceType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd",
      name = "Security"
   )
   public JAXBElement<SecurityHeaderType> createSecurity(SecurityHeaderType var1) {
      return new JAXBElement(_Security_QNAME, SecurityHeaderType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd",
      name = "SecurityTokenReference"
   )
   public JAXBElement<SecurityTokenReferenceType> createSecurityTokenReference(SecurityTokenReferenceType var1) {
      return new JAXBElement(_SecurityTokenReference_QNAME, SecurityTokenReferenceType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd",
      name = "BinarySecurityToken"
   )
   public JAXBElement<BinarySecurityTokenType> createBinarySecurityToken(BinarySecurityTokenType var1) {
      return new JAXBElement(_BinarySecurityToken_QNAME, BinarySecurityTokenType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd",
      name = "KeyIdentifier"
   )
   public JAXBElement<KeyIdentifierType> createKeyIdentifier(KeyIdentifierType var1) {
      return new JAXBElement(_KeyIdentifier_QNAME, KeyIdentifierType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd",
      name = "TransformationParameters"
   )
   public JAXBElement<TransformationParametersType> createTransformationParameters(TransformationParametersType var1) {
      return new JAXBElement(_TransformationParameters_QNAME, TransformationParametersType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd",
      name = "UsernameToken"
   )
   public JAXBElement<UsernameTokenType> createUsernameToken(UsernameTokenType var1) {
      return new JAXBElement(_UsernameToken_QNAME, UsernameTokenType.class, (Class)null, var1);
   }
}

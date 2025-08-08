package oasis.names.tc.saml._2_0.assertion_;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;

@XmlRegistry
public class ObjectFactory {
   private static final QName _Assertion_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "Assertion");
   private static final QName _AudienceRestriction_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "AudienceRestriction");
   private static final QName _AuthnContext_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "AuthnContext");
   private static final QName _Condition_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "Condition");
   private static final QName _AuthnStatement_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "AuthnStatement");
   private static final QName _SubjectConfirmation_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "SubjectConfirmation");
   private static final QName _Issuer_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "Issuer");
   private static final QName _NameID_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "NameID");
   private static final QName _AttributeStatement_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "AttributeStatement");
   private static final QName _Attribute_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "Attribute");
   private static final QName _Subject_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "Subject");
   private static final QName _Advice_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "Advice");
   private static final QName _SubjectConfirmationData_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "SubjectConfirmationData");
   private static final QName _Conditions_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "Conditions");
   private static final QName _AttributeValue_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "AttributeValue");
   private static final QName _AuthnContextClassRef_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "AuthnContextClassRef");
   private static final QName _Audience_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "Audience");
   private static final QName _ProxyRestriction_QNAME = new QName("urn:oasis:names:tc:SAML:2.0:assertion", "ProxyRestriction");

   public AssertionType createAssertionType() {
      return new AssertionType();
   }

   public SubjectConfirmationType createSubjectConfirmationType() {
      return new SubjectConfirmationType();
   }

   public AuthnStatementType createAuthnStatementType() {
      return new AuthnStatementType();
   }

   public AttributeType createAttributeType() {
      return new AttributeType();
   }

   public KeyInfoConfirmationDataType createKeyInfoConfirmationDataType() {
      return new KeyInfoConfirmationDataType();
   }

   public ProxyRestrictionType createProxyRestrictionType() {
      return new ProxyRestrictionType();
   }

   public SubjectConfirmationDataType createSubjectConfirmationDataType() {
      return new SubjectConfirmationDataType();
   }

   public NameIDType createNameIDType() {
      return new NameIDType();
   }

   public AdviceType createAdviceType() {
      return new AdviceType();
   }

   public AuthnContextType createAuthnContextType() {
      return new AuthnContextType();
   }

   public AttributeStatementType createAttributeStatementType() {
      return new AttributeStatementType();
   }

   public SubjectType createSubjectType() {
      return new SubjectType();
   }

   public ConditionsType createConditionsType() {
      return new ConditionsType();
   }

   public AudienceRestrictionType createAudienceRestrictionType() {
      return new AudienceRestrictionType();
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Assertion"
   )
   public JAXBElement<AssertionType> createAssertion(AssertionType value) {
      return new JAXBElement(_Assertion_QNAME, AssertionType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "AudienceRestriction"
   )
   public JAXBElement<AudienceRestrictionType> createAudienceRestriction(AudienceRestrictionType value) {
      return new JAXBElement(_AudienceRestriction_QNAME, AudienceRestrictionType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "AuthnContext"
   )
   public JAXBElement<AuthnContextType> createAuthnContext(AuthnContextType value) {
      return new JAXBElement(_AuthnContext_QNAME, AuthnContextType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Condition"
   )
   public JAXBElement<ConditionAbstractType> createCondition(ConditionAbstractType value) {
      return new JAXBElement(_Condition_QNAME, ConditionAbstractType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "AuthnStatement"
   )
   public JAXBElement<AuthnStatementType> createAuthnStatement(AuthnStatementType value) {
      return new JAXBElement(_AuthnStatement_QNAME, AuthnStatementType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "SubjectConfirmation"
   )
   public JAXBElement<SubjectConfirmationType> createSubjectConfirmation(SubjectConfirmationType value) {
      return new JAXBElement(_SubjectConfirmation_QNAME, SubjectConfirmationType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Issuer"
   )
   public JAXBElement<NameIDType> createIssuer(NameIDType value) {
      return new JAXBElement(_Issuer_QNAME, NameIDType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "NameID"
   )
   public JAXBElement<NameIDType> createNameID(NameIDType value) {
      return new JAXBElement(_NameID_QNAME, NameIDType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "AttributeStatement"
   )
   public JAXBElement<AttributeStatementType> createAttributeStatement(AttributeStatementType value) {
      return new JAXBElement(_AttributeStatement_QNAME, AttributeStatementType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Attribute"
   )
   public JAXBElement<AttributeType> createAttribute(AttributeType value) {
      return new JAXBElement(_Attribute_QNAME, AttributeType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Subject"
   )
   public JAXBElement<SubjectType> createSubject(SubjectType value) {
      return new JAXBElement(_Subject_QNAME, SubjectType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Advice"
   )
   public JAXBElement<AdviceType> createAdvice(AdviceType value) {
      return new JAXBElement(_Advice_QNAME, AdviceType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "SubjectConfirmationData"
   )
   public JAXBElement<SubjectConfirmationDataType> createSubjectConfirmationData(SubjectConfirmationDataType value) {
      return new JAXBElement(_SubjectConfirmationData_QNAME, SubjectConfirmationDataType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Conditions"
   )
   public JAXBElement<ConditionsType> createConditions(ConditionsType value) {
      return new JAXBElement(_Conditions_QNAME, ConditionsType.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "AttributeValue"
   )
   public JAXBElement<String> createAttributeValue(String value) {
      return new JAXBElement(_AttributeValue_QNAME, String.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "AuthnContextClassRef"
   )
   public JAXBElement<String> createAuthnContextClassRef(String value) {
      return new JAXBElement(_AuthnContextClassRef_QNAME, String.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Audience"
   )
   public JAXBElement<String> createAudience(String value) {
      return new JAXBElement(_Audience_QNAME, String.class, (Class)null, value);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "ProxyRestriction"
   )
   public JAXBElement<ProxyRestrictionType> createProxyRestriction(ProxyRestrictionType value) {
      return new JAXBElement(_ProxyRestriction_QNAME, ProxyRestrictionType.class, (Class)null, value);
   }
}

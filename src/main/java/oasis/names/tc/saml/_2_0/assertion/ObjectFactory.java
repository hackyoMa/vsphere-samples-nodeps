package oasis.names.tc.saml._2_0.assertion;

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

   public ConditionsType createConditionsType() {
      return new ConditionsType();
   }

   public AuthnContextType createAuthnContextType() {
      return new AuthnContextType();
   }

   public SubjectConfirmationDataType createSubjectConfirmationDataType() {
      return new SubjectConfirmationDataType();
   }

   public SubjectType createSubjectType() {
      return new SubjectType();
   }

   public SubjectConfirmationType createSubjectConfirmationType() {
      return new SubjectConfirmationType();
   }

   public AdviceType createAdviceType() {
      return new AdviceType();
   }

   public AuthnStatementType createAuthnStatementType() {
      return new AuthnStatementType();
   }

   public AssertionType createAssertionType() {
      return new AssertionType();
   }

   public NameIDType createNameIDType() {
      return new NameIDType();
   }

   public ProxyRestrictionType createProxyRestrictionType() {
      return new ProxyRestrictionType();
   }

   public AttributeType createAttributeType() {
      return new AttributeType();
   }

   public AttributeStatementType createAttributeStatementType() {
      return new AttributeStatementType();
   }

   public AudienceRestrictionType createAudienceRestrictionType() {
      return new AudienceRestrictionType();
   }

   public KeyInfoConfirmationDataType createKeyInfoConfirmationDataType() {
      return new KeyInfoConfirmationDataType();
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Assertion"
   )
   public JAXBElement<AssertionType> createAssertion(AssertionType var1) {
      return new JAXBElement(_Assertion_QNAME, AssertionType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "AudienceRestriction"
   )
   public JAXBElement<AudienceRestrictionType> createAudienceRestriction(AudienceRestrictionType var1) {
      return new JAXBElement(_AudienceRestriction_QNAME, AudienceRestrictionType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "AuthnContext"
   )
   public JAXBElement<AuthnContextType> createAuthnContext(AuthnContextType var1) {
      return new JAXBElement(_AuthnContext_QNAME, AuthnContextType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Condition"
   )
   public JAXBElement<ConditionAbstractType> createCondition(ConditionAbstractType var1) {
      return new JAXBElement(_Condition_QNAME, ConditionAbstractType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "AuthnStatement"
   )
   public JAXBElement<AuthnStatementType> createAuthnStatement(AuthnStatementType var1) {
      return new JAXBElement(_AuthnStatement_QNAME, AuthnStatementType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "SubjectConfirmation"
   )
   public JAXBElement<SubjectConfirmationType> createSubjectConfirmation(SubjectConfirmationType var1) {
      return new JAXBElement(_SubjectConfirmation_QNAME, SubjectConfirmationType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Issuer"
   )
   public JAXBElement<NameIDType> createIssuer(NameIDType var1) {
      return new JAXBElement(_Issuer_QNAME, NameIDType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "NameID"
   )
   public JAXBElement<NameIDType> createNameID(NameIDType var1) {
      return new JAXBElement(_NameID_QNAME, NameIDType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "AttributeStatement"
   )
   public JAXBElement<AttributeStatementType> createAttributeStatement(AttributeStatementType var1) {
      return new JAXBElement(_AttributeStatement_QNAME, AttributeStatementType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Attribute"
   )
   public JAXBElement<AttributeType> createAttribute(AttributeType var1) {
      return new JAXBElement(_Attribute_QNAME, AttributeType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Subject"
   )
   public JAXBElement<SubjectType> createSubject(SubjectType var1) {
      return new JAXBElement(_Subject_QNAME, SubjectType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Advice"
   )
   public JAXBElement<AdviceType> createAdvice(AdviceType var1) {
      return new JAXBElement(_Advice_QNAME, AdviceType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "SubjectConfirmationData"
   )
   public JAXBElement<SubjectConfirmationDataType> createSubjectConfirmationData(SubjectConfirmationDataType var1) {
      return new JAXBElement(_SubjectConfirmationData_QNAME, SubjectConfirmationDataType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Conditions"
   )
   public JAXBElement<ConditionsType> createConditions(ConditionsType var1) {
      return new JAXBElement(_Conditions_QNAME, ConditionsType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "AttributeValue"
   )
   public JAXBElement<Object> createAttributeValue(Object var1) {
      return new JAXBElement(_AttributeValue_QNAME, Object.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "AuthnContextClassRef"
   )
   public JAXBElement<String> createAuthnContextClassRef(String var1) {
      return new JAXBElement(_AuthnContextClassRef_QNAME, String.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "Audience"
   )
   public JAXBElement<String> createAudience(String var1) {
      return new JAXBElement(_Audience_QNAME, String.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      name = "ProxyRestriction"
   )
   public JAXBElement<ProxyRestrictionType> createProxyRestriction(ProxyRestrictionType var1) {
      return new JAXBElement(_ProxyRestriction_QNAME, ProxyRestrictionType.class, (Class)null, var1);
   }
}

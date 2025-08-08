package oasis.names.tc.saml._2_0.assertion;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlID;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.adapters.CollapsedStringAdapter;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import javax.xml.datatype.XMLGregorianCalendar;
import org.w3._2000._09.xmldsig.SignatureType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AssertionType",
   propOrder = {"issuer", "signature", "subject", "conditions", "advice", "authnStatement", "attributeStatement"}
)
public class AssertionType {
   @XmlElement(
      name = "Issuer",
      required = true
   )
   protected NameIDType issuer;
   @XmlElement(
      name = "Signature",
      namespace = "http://www.w3.org/2000/09/xmldsig#",
      required = true
   )
   protected SignatureType signature;
   @XmlElement(
      name = "Subject",
      required = true
   )
   protected SubjectType subject;
   @XmlElement(
      name = "Conditions",
      required = true
   )
   protected ConditionsType conditions;
   @XmlElement(
      name = "Advice"
   )
   protected AdviceType advice;
   @XmlElement(
      name = "AuthnStatement",
      required = true
   )
   protected AuthnStatementType authnStatement;
   @XmlElement(
      name = "AttributeStatement"
   )
   protected AttributeStatementType attributeStatement;
   @XmlAttribute(
      name = "Version",
      required = true
   )
   protected String version;
   @XmlAttribute(
      name = "ID",
      required = true
   )
   @XmlJavaTypeAdapter(CollapsedStringAdapter.class)
   @XmlID
   protected String id;
   @XmlAttribute(
      name = "IssueInstant",
      required = true
   )
   protected XMLGregorianCalendar issueInstant;

   public NameIDType getIssuer() {
      return this.issuer;
   }

   public void setIssuer(NameIDType var1) {
      this.issuer = var1;
   }

   public SignatureType getSignature() {
      return this.signature;
   }

   public void setSignature(SignatureType var1) {
      this.signature = var1;
   }

   public SubjectType getSubject() {
      return this.subject;
   }

   public void setSubject(SubjectType var1) {
      this.subject = var1;
   }

   public ConditionsType getConditions() {
      return this.conditions;
   }

   public void setConditions(ConditionsType var1) {
      this.conditions = var1;
   }

   public AdviceType getAdvice() {
      return this.advice;
   }

   public void setAdvice(AdviceType var1) {
      this.advice = var1;
   }

   public AuthnStatementType getAuthnStatement() {
      return this.authnStatement;
   }

   public void setAuthnStatement(AuthnStatementType var1) {
      this.authnStatement = var1;
   }

   public AttributeStatementType getAttributeStatement() {
      return this.attributeStatement;
   }

   public void setAttributeStatement(AttributeStatementType var1) {
      this.attributeStatement = var1;
   }

   public String getVersion() {
      return this.version == null ? "2.0" : this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public String getID() {
      return this.id;
   }

   public void setID(String var1) {
      this.id = var1;
   }

   public XMLGregorianCalendar getIssueInstant() {
      return this.issueInstant;
   }

   public void setIssueInstant(XMLGregorianCalendar var1) {
      this.issueInstant = var1;
   }
}

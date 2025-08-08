package oasis.names.tc.saml._2_0.assertion_;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElements;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;
import org.w3._2000._09.xmldsig_.SignatureType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AssertionType",
   propOrder = {"issuer", "signature", "subject", "conditions", "advice", "authnStatementOrAttributeStatement"}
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
   @XmlElements({@XmlElement(
   name = "AuthnStatement",
   type = AuthnStatementType.class
), @XmlElement(
   name = "AttributeStatement",
   type = AttributeStatementType.class
)})
   protected List<StatementAbstractType> authnStatementOrAttributeStatement;
   @XmlAttribute(
      name = "Version",
      required = true
   )
   protected String version;
   @XmlAttribute(
      name = "ID",
      required = true
   )
   protected String id;
   @XmlAttribute(
      name = "IssueInstant",
      required = true
   )
   protected XMLGregorianCalendar issueInstant;

   public NameIDType getIssuer() {
      return this.issuer;
   }

   public void setIssuer(NameIDType value) {
      this.issuer = value;
   }

   public SignatureType getSignature() {
      return this.signature;
   }

   public void setSignature(SignatureType value) {
      this.signature = value;
   }

   public SubjectType getSubject() {
      return this.subject;
   }

   public void setSubject(SubjectType value) {
      this.subject = value;
   }

   public ConditionsType getConditions() {
      return this.conditions;
   }

   public void setConditions(ConditionsType value) {
      this.conditions = value;
   }

   public AdviceType getAdvice() {
      return this.advice;
   }

   public void setAdvice(AdviceType value) {
      this.advice = value;
   }

   public List<StatementAbstractType> getAuthnStatementOrAttributeStatement() {
      if (this.authnStatementOrAttributeStatement == null) {
         this.authnStatementOrAttributeStatement = new ArrayList();
      }

      return this.authnStatementOrAttributeStatement;
   }

   public String getVersion() {
      return this.version == null ? "2.0" : this.version;
   }

   public void setVersion(String value) {
      this.version = value;
   }

   public String getID() {
      return this.id;
   }

   public void setID(String value) {
      this.id = value;
   }

   public XMLGregorianCalendar getIssueInstant() {
      return this.issueInstant;
   }

   public void setIssueInstant(XMLGregorianCalendar value) {
      this.issueInstant = value;
   }
}

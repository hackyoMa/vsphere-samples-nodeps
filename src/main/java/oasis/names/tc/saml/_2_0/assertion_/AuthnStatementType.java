package oasis.names.tc.saml._2_0.assertion_;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AuthnStatementType",
   propOrder = {"authnContext"}
)
public class AuthnStatementType extends StatementAbstractType {
   @XmlElement(
      name = "AuthnContext",
      required = true
   )
   protected AuthnContextType authnContext;
   @XmlAttribute(
      name = "AuthnInstant",
      required = true
   )
   protected XMLGregorianCalendar authnInstant;
   @XmlAttribute(
      name = "SessionIndex"
   )
   protected String sessionIndex;
   @XmlAttribute(
      name = "SessionNotOnOrAfter",
      required = false
   )
   private XMLGregorianCalendar sessionNotOnOrAfter;

   public AuthnContextType getAuthnContext() {
      return this.authnContext;
   }

   public void setAuthnContext(AuthnContextType value) {
      this.authnContext = value;
   }

   public XMLGregorianCalendar getAuthnInstant() {
      return this.authnInstant;
   }

   public void setAuthnInstant(XMLGregorianCalendar value) {
      this.authnInstant = value;
   }

   public void setSessionIndex(String sessionIndex) {
      this.sessionIndex = sessionIndex;
   }

   public String getSessionIndex() {
      return this.sessionIndex;
   }

   public XMLGregorianCalendar getSessionNotOnOrAfter() {
      return this.sessionNotOnOrAfter;
   }

   public void setSessionNotOnOrAfter(XMLGregorianCalendar sessionNotOnOrAfter) {
      this.sessionNotOnOrAfter = sessionNotOnOrAfter;
   }
}

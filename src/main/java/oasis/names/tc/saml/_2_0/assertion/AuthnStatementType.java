package oasis.names.tc.saml._2_0.assertion;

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

   public AuthnContextType getAuthnContext() {
      return this.authnContext;
   }

   public void setAuthnContext(AuthnContextType var1) {
      this.authnContext = var1;
   }

   public XMLGregorianCalendar getAuthnInstant() {
      return this.authnInstant;
   }

   public void setAuthnInstant(XMLGregorianCalendar var1) {
      this.authnInstant = var1;
   }
}

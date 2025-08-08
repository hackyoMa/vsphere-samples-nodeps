package oasis.names.tc.saml._2_0.assertion;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElements;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ConditionsType",
   propOrder = {"conditionOrAudienceRestrictionOrProxyRestriction"}
)
public class ConditionsType {
   @XmlElements({@XmlElement(
   name = "ProxyRestriction",
   type = ProxyRestrictionType.class
), @XmlElement(
   name = "AudienceRestriction",
   type = AudienceRestrictionType.class
), @XmlElement(
   name = "Condition"
)})
   protected List<ConditionAbstractType> conditionOrAudienceRestrictionOrProxyRestriction;
   @XmlAttribute(
      name = "NotBefore",
      required = true
   )
   protected XMLGregorianCalendar notBefore;
   @XmlAttribute(
      name = "NotOnOrAfter",
      required = true
   )
   protected XMLGregorianCalendar notOnOrAfter;

   public List<ConditionAbstractType> getConditionOrAudienceRestrictionOrProxyRestriction() {
      if (this.conditionOrAudienceRestrictionOrProxyRestriction == null) {
         this.conditionOrAudienceRestrictionOrProxyRestriction = new ArrayList();
      }

      return this.conditionOrAudienceRestrictionOrProxyRestriction;
   }

   public XMLGregorianCalendar getNotBefore() {
      return this.notBefore;
   }

   public void setNotBefore(XMLGregorianCalendar var1) {
      this.notBefore = var1;
   }

   public XMLGregorianCalendar getNotOnOrAfter() {
      return this.notOnOrAfter;
   }

   public void setNotOnOrAfter(XMLGregorianCalendar var1) {
      this.notOnOrAfter = var1;
   }
}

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

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ConditionsType",
   propOrder = {"conditionOrAudienceRestrictionOrOneTimeUseOrProxyRestriction"}
)
public class ConditionsType {
   @XmlElements({@XmlElement(
   name = "Condition"
), @XmlElement(
   name = "AudienceRestriction",
   type = AudienceRestrictionType.class
), @XmlElement(
   name = "OneTimeUse",
   type = OneTimeUseType.class
), @XmlElement(
   name = "ProxyRestriction",
   type = ProxyRestrictionType.class
)})
   protected List<ConditionAbstractType> conditionOrAudienceRestrictionOrOneTimeUseOrProxyRestriction;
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

   public List<ConditionAbstractType> getConditionOrAudienceRestrictionOrOneTimeUseOrProxyRestriction() {
      if (this.conditionOrAudienceRestrictionOrOneTimeUseOrProxyRestriction == null) {
         this.conditionOrAudienceRestrictionOrOneTimeUseOrProxyRestriction = new ArrayList();
      }

      return this.conditionOrAudienceRestrictionOrOneTimeUseOrProxyRestriction;
   }

   public XMLGregorianCalendar getNotBefore() {
      return this.notBefore;
   }

   public void setNotBefore(XMLGregorianCalendar value) {
      this.notBefore = value;
   }

   public XMLGregorianCalendar getNotOnOrAfter() {
      return this.notOnOrAfter;
   }

   public void setNotOnOrAfter(XMLGregorianCalendar value) {
      this.notOnOrAfter = value;
   }
}

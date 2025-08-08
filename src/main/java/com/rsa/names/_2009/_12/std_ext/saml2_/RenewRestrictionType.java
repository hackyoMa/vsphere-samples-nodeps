package com.rsa.names._2009._12.std_ext.saml2_;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import oasis.names.tc.saml._2_0.assertion_.ConditionAbstractType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RenewRestrictionType"
)
public class RenewRestrictionType extends ConditionAbstractType {
   @XmlAttribute(
      name = "Count"
   )
   @XmlSchemaType(
      name = "nonNegativeInteger"
   )
   protected BigInteger count;
   @XmlAttribute(
      name = "Postdatable"
   )
   protected Boolean postdatable;
   @XmlAttribute(
      name = "RenewExpired"
   )
   protected Boolean renewExpired;

   public BigInteger getCount() {
      return this.count == null ? new BigInteger("0") : this.count;
   }

   public void setCount(BigInteger value) {
      this.count = value;
   }

   public boolean isPostdatable() {
      return this.postdatable == null ? false : this.postdatable;
   }

   public void setPostdatable(Boolean value) {
      this.postdatable = value;
   }

   public boolean isRenewExpired() {
      return this.renewExpired == null ? false : this.renewExpired;
   }

   public void setRenewExpired(Boolean value) {
      this.renewExpired = value;
   }
}

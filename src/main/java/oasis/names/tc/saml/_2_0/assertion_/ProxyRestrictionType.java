package oasis.names.tc.saml._2_0.assertion_;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProxyRestrictionType"
)
public class ProxyRestrictionType extends ConditionAbstractType {
   @XmlAttribute(
      name = "Count"
   )
   @XmlSchemaType(
      name = "nonNegativeInteger"
   )
   protected BigInteger count;

   public BigInteger getCount() {
      return this.count;
   }

   public void setCount(BigInteger value) {
      this.count = value;
   }
}

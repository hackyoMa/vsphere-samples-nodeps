package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NegatableExpression",
   propOrder = {"negate"}
)
@XmlSeeAlso({IntExpression.class, MacAddress.class, IpAddress.class, StringExpression.class, DvsIpPort.class})
public class NegatableExpression extends DynamicData {
   protected Boolean negate;

   public Boolean isNegate() {
      return this.negate;
   }

   public void setNegate(Boolean var1) {
      this.negate = var1;
   }
}

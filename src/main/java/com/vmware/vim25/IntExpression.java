package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "IntExpression",
   propOrder = {"value"}
)
public class IntExpression extends NegatableExpression {
   protected Integer value;

   public Integer getValue() {
      return this.value;
   }

   public void setValue(Integer var1) {
      this.value = var1;
   }
}

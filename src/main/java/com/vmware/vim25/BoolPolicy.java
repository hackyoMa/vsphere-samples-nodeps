package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "BoolPolicy",
   propOrder = {"value"}
)
public class BoolPolicy extends InheritablePolicy {
   protected Boolean value;

   public Boolean isValue() {
      return this.value;
   }

   public void setValue(Boolean var1) {
      this.value = var1;
   }
}

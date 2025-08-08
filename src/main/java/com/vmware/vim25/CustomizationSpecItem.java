package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationSpecItem",
   propOrder = {"info", "spec"}
)
public class CustomizationSpecItem extends DynamicData {
   @XmlElement(
      required = true
   )
   protected CustomizationSpecInfo info;
   @XmlElement(
      required = true
   )
   protected CustomizationSpec spec;

   public CustomizationSpecInfo getInfo() {
      return this.info;
   }

   public void setInfo(CustomizationSpecInfo var1) {
      this.info = var1;
   }

   public CustomizationSpec getSpec() {
      return this.spec;
   }

   public void setSpec(CustomizationSpec var1) {
      this.spec = var1;
   }
}

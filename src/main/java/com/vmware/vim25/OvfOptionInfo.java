package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfOptionInfo",
   propOrder = {"option", "description"}
)
public class OvfOptionInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String option;
   @XmlElement(
      required = true
   )
   protected LocalizableMessage description;

   public String getOption() {
      return this.option;
   }

   public void setOption(String var1) {
      this.option = var1;
   }

   public LocalizableMessage getDescription() {
      return this.description;
   }

   public void setDescription(LocalizableMessage var1) {
      this.description = var1;
   }
}

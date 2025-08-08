package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "BoolOption",
   propOrder = {"supported", "defaultValue"}
)
public class BoolOption extends OptionType {
   protected boolean supported;
   protected boolean defaultValue;

   public boolean isSupported() {
      return this.supported;
   }

   public void setSupported(boolean var1) {
      this.supported = var1;
   }

   public boolean isDefaultValue() {
      return this.defaultValue;
   }

   public void setDefaultValue(boolean var1) {
      this.defaultValue = var1;
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareUplinkLacpPolicy",
   propOrder = {"enable", "mode"}
)
public class VMwareUplinkLacpPolicy extends InheritablePolicy {
   protected BoolPolicy enable;
   protected StringPolicy mode;

   public BoolPolicy getEnable() {
      return this.enable;
   }

   public void setEnable(BoolPolicy var1) {
      this.enable = var1;
   }

   public StringPolicy getMode() {
      return this.mode;
   }

   public void setMode(StringPolicy var1) {
      this.mode = var1;
   }
}

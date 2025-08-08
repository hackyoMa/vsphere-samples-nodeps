package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSSecurityPolicy",
   propOrder = {"allowPromiscuous", "macChanges", "forgedTransmits"}
)
public class DVSSecurityPolicy extends InheritablePolicy {
   protected BoolPolicy allowPromiscuous;
   protected BoolPolicy macChanges;
   protected BoolPolicy forgedTransmits;

   public BoolPolicy getAllowPromiscuous() {
      return this.allowPromiscuous;
   }

   public void setAllowPromiscuous(BoolPolicy var1) {
      this.allowPromiscuous = var1;
   }

   public BoolPolicy getMacChanges() {
      return this.macChanges;
   }

   public void setMacChanges(BoolPolicy var1) {
      this.macChanges = var1;
   }

   public BoolPolicy getForgedTransmits() {
      return this.forgedTransmits;
   }

   public void setForgedTransmits(BoolPolicy var1) {
      this.forgedTransmits = var1;
   }
}

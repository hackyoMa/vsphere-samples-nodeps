package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNetworkSecurityPolicy",
   propOrder = {"allowPromiscuous", "macChanges", "forgedTransmits"}
)
public class HostNetworkSecurityPolicy extends DynamicData {
   protected Boolean allowPromiscuous;
   protected Boolean macChanges;
   protected Boolean forgedTransmits;

   public Boolean isAllowPromiscuous() {
      return this.allowPromiscuous;
   }

   public void setAllowPromiscuous(Boolean var1) {
      this.allowPromiscuous = var1;
   }

   public Boolean isMacChanges() {
      return this.macChanges;
   }

   public void setMacChanges(Boolean var1) {
      this.macChanges = var1;
   }

   public Boolean isForgedTransmits() {
      return this.forgedTransmits;
   }

   public void setForgedTransmits(Boolean var1) {
      this.forgedTransmits = var1;
   }
}

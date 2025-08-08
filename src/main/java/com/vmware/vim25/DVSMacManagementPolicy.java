package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSMacManagementPolicy",
   propOrder = {"allowPromiscuous", "macChanges", "forgedTransmits", "macLearningPolicy"}
)
public class DVSMacManagementPolicy extends InheritablePolicy {
   protected Boolean allowPromiscuous;
   protected Boolean macChanges;
   protected Boolean forgedTransmits;
   protected DVSMacLearningPolicy macLearningPolicy;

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

   public DVSMacLearningPolicy getMacLearningPolicy() {
      return this.macLearningPolicy;
   }

   public void setMacLearningPolicy(DVSMacLearningPolicy var1) {
      this.macLearningPolicy = var1;
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "TemplateUpgradeFailedEvent",
   propOrder = {"reason"}
)
public class TemplateUpgradeFailedEvent extends TemplateUpgradeEvent {
   @XmlElement(
      required = true
   )
   protected LocalizedMethodFault reason;

   public LocalizedMethodFault getReason() {
      return this.reason;
   }

   public void setReason(LocalizedMethodFault var1) {
      this.reason = var1;
   }
}

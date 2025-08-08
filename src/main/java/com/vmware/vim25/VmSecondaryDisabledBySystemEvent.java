package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmSecondaryDisabledBySystemEvent",
   propOrder = {"reason"}
)
public class VmSecondaryDisabledBySystemEvent extends VmEvent {
   protected LocalizedMethodFault reason;

   public LocalizedMethodFault getReason() {
      return this.reason;
   }

   public void setReason(LocalizedMethodFault var1) {
      this.reason = var1;
   }
}

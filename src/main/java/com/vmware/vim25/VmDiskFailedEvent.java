package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmDiskFailedEvent",
   propOrder = {"disk", "reason"}
)
public class VmDiskFailedEvent extends VmEvent {
   @XmlElement(
      required = true
   )
   protected String disk;
   @XmlElement(
      required = true
   )
   protected LocalizedMethodFault reason;

   public String getDisk() {
      return this.disk;
   }

   public void setDisk(String var1) {
      this.disk = var1;
   }

   public LocalizedMethodFault getReason() {
      return this.reason;
   }

   public void setReason(LocalizedMethodFault var1) {
      this.reason = var1;
   }
}

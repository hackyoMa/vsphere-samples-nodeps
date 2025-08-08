package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualNVDIMM",
   propOrder = {"capacityInMB"}
)
public class VirtualNVDIMM extends VirtualDevice {
   protected long capacityInMB;

   public long getCapacityInMB() {
      return this.capacityInMB;
   }

   public void setCapacityInMB(long var1) {
      this.capacityInMB = var1;
   }
}

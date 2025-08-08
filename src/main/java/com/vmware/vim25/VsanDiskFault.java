package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanDiskFault",
   propOrder = {"device"}
)
@XmlSeeAlso({DiskIsNonLocal.class, DiskIsLastRemainingNonSSD.class, DuplicateDisks.class, DiskTooSmall.class, DiskHasPartitions.class, DiskIsUSB.class, VsanIncompatibleDiskMapping.class, InsufficientDisks.class})
public class VsanDiskFault extends VsanFault {
   protected String device;

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }
}

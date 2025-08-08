package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualSCSIController",
   propOrder = {"hotAddRemove", "sharedBus", "scsiCtlrUnitNumber"}
)
@XmlSeeAlso({VirtualLsiLogicController.class, ParaVirtualSCSIController.class, VirtualBusLogicController.class, VirtualLsiLogicSASController.class})
public class VirtualSCSIController extends VirtualController {
   protected Boolean hotAddRemove;
   @XmlElement(
      required = true
   )
   protected VirtualSCSISharing sharedBus;
   protected Integer scsiCtlrUnitNumber;

   public Boolean isHotAddRemove() {
      return this.hotAddRemove;
   }

   public void setHotAddRemove(Boolean var1) {
      this.hotAddRemove = var1;
   }

   public VirtualSCSISharing getSharedBus() {
      return this.sharedBus;
   }

   public void setSharedBus(VirtualSCSISharing var1) {
      this.sharedBus = var1;
   }

   public Integer getScsiCtlrUnitNumber() {
      return this.scsiCtlrUnitNumber;
   }

   public void setScsiCtlrUnitNumber(Integer var1) {
      this.scsiCtlrUnitNumber = var1;
   }
}

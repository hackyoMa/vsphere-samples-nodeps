package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualSCSIControllerOption",
   propOrder = {"numSCSIDisks", "numSCSICdroms", "numSCSIPassthrough", "sharing", "defaultSharedIndex", "hotAddRemove", "scsiCtlrUnitNumber"}
)
@XmlSeeAlso({ParaVirtualSCSIControllerOption.class, VirtualLsiLogicSASControllerOption.class, VirtualLsiLogicControllerOption.class, VirtualBusLogicControllerOption.class})
public class VirtualSCSIControllerOption extends VirtualControllerOption {
   @XmlElement(
      required = true
   )
   protected IntOption numSCSIDisks;
   @XmlElement(
      required = true
   )
   protected IntOption numSCSICdroms;
   @XmlElement(
      required = true
   )
   protected IntOption numSCSIPassthrough;
   @XmlElement(
      required = true
   )
   protected List<VirtualSCSISharing> sharing;
   protected int defaultSharedIndex;
   @XmlElement(
      required = true
   )
   protected BoolOption hotAddRemove;
   protected int scsiCtlrUnitNumber;

   public IntOption getNumSCSIDisks() {
      return this.numSCSIDisks;
   }

   public void setNumSCSIDisks(IntOption var1) {
      this.numSCSIDisks = var1;
   }

   public IntOption getNumSCSICdroms() {
      return this.numSCSICdroms;
   }

   public void setNumSCSICdroms(IntOption var1) {
      this.numSCSICdroms = var1;
   }

   public IntOption getNumSCSIPassthrough() {
      return this.numSCSIPassthrough;
   }

   public void setNumSCSIPassthrough(IntOption var1) {
      this.numSCSIPassthrough = var1;
   }

   public List<VirtualSCSISharing> getSharing() {
      if (this.sharing == null) {
         this.sharing = new ArrayList();
      }

      return this.sharing;
   }

   public int getDefaultSharedIndex() {
      return this.defaultSharedIndex;
   }

   public void setDefaultSharedIndex(int var1) {
      this.defaultSharedIndex = var1;
   }

   public BoolOption getHotAddRemove() {
      return this.hotAddRemove;
   }

   public void setHotAddRemove(BoolOption var1) {
      this.hotAddRemove = var1;
   }

   public int getScsiCtlrUnitNumber() {
      return this.scsiCtlrUnitNumber;
   }

   public void setScsiCtlrUnitNumber(int var1) {
      this.scsiCtlrUnitNumber = var1;
   }
}

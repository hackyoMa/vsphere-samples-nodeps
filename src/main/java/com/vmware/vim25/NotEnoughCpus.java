package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NotEnoughCpus",
   propOrder = {"numCpuDest", "numCpuVm"}
)
@XmlSeeAlso({NotEnoughLogicalCpus.class})
public class NotEnoughCpus extends VirtualHardwareCompatibilityIssue {
   protected int numCpuDest;
   protected int numCpuVm;

   public int getNumCpuDest() {
      return this.numCpuDest;
   }

   public void setNumCpuDest(int var1) {
      this.numCpuDest = var1;
   }

   public int getNumCpuVm() {
      return this.numCpuVm;
   }

   public void setNumCpuVm(int var1) {
      this.numCpuVm = var1;
   }
}

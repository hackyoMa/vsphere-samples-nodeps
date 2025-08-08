package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NumVirtualCoresPerSocketNotSupported",
   propOrder = {"maxSupportedCoresPerSocketDest", "numCoresPerSocketVm"}
)
public class NumVirtualCoresPerSocketNotSupported extends VirtualHardwareCompatibilityIssue {
   protected int maxSupportedCoresPerSocketDest;
   protected int numCoresPerSocketVm;

   public int getMaxSupportedCoresPerSocketDest() {
      return this.maxSupportedCoresPerSocketDest;
   }

   public void setMaxSupportedCoresPerSocketDest(int var1) {
      this.maxSupportedCoresPerSocketDest = var1;
   }

   public int getNumCoresPerSocketVm() {
      return this.numCoresPerSocketVm;
   }

   public void setNumCoresPerSocketVm(int var1) {
      this.numCoresPerSocketVm = var1;
   }
}

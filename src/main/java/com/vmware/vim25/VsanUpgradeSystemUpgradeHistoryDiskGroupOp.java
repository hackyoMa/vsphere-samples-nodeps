package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanUpgradeSystemUpgradeHistoryDiskGroupOp",
   propOrder = {"operation", "diskMapping"}
)
public class VsanUpgradeSystemUpgradeHistoryDiskGroupOp extends VsanUpgradeSystemUpgradeHistoryItem {
   @XmlElement(
      required = true
   )
   protected String operation;
   @XmlElement(
      required = true
   )
   protected VsanHostDiskMapping diskMapping;

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }

   public VsanHostDiskMapping getDiskMapping() {
      return this.diskMapping;
   }

   public void setDiskMapping(VsanHostDiskMapping var1) {
      this.diskMapping = var1;
   }
}

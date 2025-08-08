package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FaultToleranceSecondaryOpResult",
   propOrder = {"vm", "powerOnAttempted", "powerOnResult"}
)
public class FaultToleranceSecondaryOpResult extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   protected boolean powerOnAttempted;
   protected ClusterPowerOnVmResult powerOnResult;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public boolean isPowerOnAttempted() {
      return this.powerOnAttempted;
   }

   public void setPowerOnAttempted(boolean var1) {
      this.powerOnAttempted = var1;
   }

   public ClusterPowerOnVmResult getPowerOnResult() {
      return this.powerOnResult;
   }

   public void setPowerOnResult(ClusterPowerOnVmResult var1) {
      this.powerOnResult = var1;
   }
}

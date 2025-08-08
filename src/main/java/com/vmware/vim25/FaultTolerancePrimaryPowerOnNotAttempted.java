package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FaultTolerancePrimaryPowerOnNotAttempted",
   propOrder = {"secondaryVm", "primaryVm"}
)
public class FaultTolerancePrimaryPowerOnNotAttempted extends VmFaultToleranceIssue {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference secondaryVm;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference primaryVm;

   public ManagedObjectReference getSecondaryVm() {
      return this.secondaryVm;
   }

   public void setSecondaryVm(ManagedObjectReference var1) {
      this.secondaryVm = var1;
   }

   public ManagedObjectReference getPrimaryVm() {
      return this.primaryVm;
   }

   public void setPrimaryVm(ManagedObjectReference var1) {
      this.primaryVm = var1;
   }
}

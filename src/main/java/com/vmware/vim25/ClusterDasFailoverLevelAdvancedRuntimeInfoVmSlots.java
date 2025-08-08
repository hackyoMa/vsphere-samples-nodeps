package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasFailoverLevelAdvancedRuntimeInfoVmSlots",
   propOrder = {"vm", "slots"}
)
public class ClusterDasFailoverLevelAdvancedRuntimeInfoVmSlots extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   protected int slots;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public int getSlots() {
      return this.slots;
   }

   public void setSlots(int var1) {
      this.slots = var1;
   }
}

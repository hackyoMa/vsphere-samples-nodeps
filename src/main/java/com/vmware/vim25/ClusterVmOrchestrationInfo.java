package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterVmOrchestrationInfo",
   propOrder = {"vm", "vmReadiness"}
)
public class ClusterVmOrchestrationInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected ClusterVmReadiness vmReadiness;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public ClusterVmReadiness getVmReadiness() {
      return this.vmReadiness;
   }

   public void setVmReadiness(ClusterVmReadiness var1) {
      this.vmReadiness = var1;
   }
}

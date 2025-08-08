package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterAttemptedVmInfo",
   propOrder = {"vm", "task"}
)
public class ClusterAttemptedVmInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   protected ManagedObjectReference task;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public ManagedObjectReference getTask() {
      return this.task;
   }

   public void setTask(ManagedObjectReference var1) {
      this.task = var1;
   }
}

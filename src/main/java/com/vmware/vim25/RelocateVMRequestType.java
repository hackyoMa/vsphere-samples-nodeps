package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RelocateVMRequestType",
   propOrder = {"_this", "spec", "priority"}
)
public class RelocateVMRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected VirtualMachineRelocateSpec spec;
   protected VirtualMachineMovePriority priority;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public VirtualMachineRelocateSpec getSpec() {
      return this.spec;
   }

   public void setSpec(VirtualMachineRelocateSpec var1) {
      this.spec = var1;
   }

   public VirtualMachineMovePriority getPriority() {
      return this.priority;
   }

   public void setPriority(VirtualMachineMovePriority var1) {
      this.priority = var1;
   }
}

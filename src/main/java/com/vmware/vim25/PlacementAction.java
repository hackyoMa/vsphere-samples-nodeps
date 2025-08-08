package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PlacementAction",
   propOrder = {"vm", "targetHost", "relocateSpec"}
)
public class PlacementAction extends ClusterAction {
   protected ManagedObjectReference vm;
   protected ManagedObjectReference targetHost;
   protected VirtualMachineRelocateSpec relocateSpec;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public ManagedObjectReference getTargetHost() {
      return this.targetHost;
   }

   public void setTargetHost(ManagedObjectReference var1) {
      this.targetHost = var1;
   }

   public VirtualMachineRelocateSpec getRelocateSpec() {
      return this.relocateSpec;
   }

   public void setRelocateSpec(VirtualMachineRelocateSpec var1) {
      this.relocateSpec = var1;
   }
}

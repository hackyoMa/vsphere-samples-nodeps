package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StoragePlacementAction",
   propOrder = {"vm", "relocateSpec", "destination", "spaceUtilBefore", "spaceDemandBefore", "spaceUtilAfter", "spaceDemandAfter", "ioLatencyBefore"}
)
public class StoragePlacementAction extends ClusterAction {
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected VirtualMachineRelocateSpec relocateSpec;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference destination;
   protected Float spaceUtilBefore;
   protected Float spaceDemandBefore;
   protected Float spaceUtilAfter;
   protected Float spaceDemandAfter;
   protected Float ioLatencyBefore;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public VirtualMachineRelocateSpec getRelocateSpec() {
      return this.relocateSpec;
   }

   public void setRelocateSpec(VirtualMachineRelocateSpec var1) {
      this.relocateSpec = var1;
   }

   public ManagedObjectReference getDestination() {
      return this.destination;
   }

   public void setDestination(ManagedObjectReference var1) {
      this.destination = var1;
   }

   public Float getSpaceUtilBefore() {
      return this.spaceUtilBefore;
   }

   public void setSpaceUtilBefore(Float var1) {
      this.spaceUtilBefore = var1;
   }

   public Float getSpaceDemandBefore() {
      return this.spaceDemandBefore;
   }

   public void setSpaceDemandBefore(Float var1) {
      this.spaceDemandBefore = var1;
   }

   public Float getSpaceUtilAfter() {
      return this.spaceUtilAfter;
   }

   public void setSpaceUtilAfter(Float var1) {
      this.spaceUtilAfter = var1;
   }

   public Float getSpaceDemandAfter() {
      return this.spaceDemandAfter;
   }

   public void setSpaceDemandAfter(Float var1) {
      this.spaceDemandAfter = var1;
   }

   public Float getIoLatencyBefore() {
      return this.ioLatencyBefore;
   }

   public void setIoLatencyBefore(Float var1) {
      this.ioLatencyBefore = var1;
   }
}

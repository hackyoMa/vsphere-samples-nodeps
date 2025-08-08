package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageMigrationAction",
   propOrder = {"vm", "relocateSpec", "source", "destination", "sizeTransferred", "spaceUtilSrcBefore", "spaceUtilDstBefore", "spaceUtilSrcAfter", "spaceUtilDstAfter", "ioLatencySrcBefore", "ioLatencyDstBefore"}
)
public class StorageMigrationAction extends ClusterAction {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected VirtualMachineRelocateSpec relocateSpec;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference source;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference destination;
   protected long sizeTransferred;
   protected Float spaceUtilSrcBefore;
   protected Float spaceUtilDstBefore;
   protected Float spaceUtilSrcAfter;
   protected Float spaceUtilDstAfter;
   protected Float ioLatencySrcBefore;
   protected Float ioLatencyDstBefore;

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

   public ManagedObjectReference getSource() {
      return this.source;
   }

   public void setSource(ManagedObjectReference var1) {
      this.source = var1;
   }

   public ManagedObjectReference getDestination() {
      return this.destination;
   }

   public void setDestination(ManagedObjectReference var1) {
      this.destination = var1;
   }

   public long getSizeTransferred() {
      return this.sizeTransferred;
   }

   public void setSizeTransferred(long var1) {
      this.sizeTransferred = var1;
   }

   public Float getSpaceUtilSrcBefore() {
      return this.spaceUtilSrcBefore;
   }

   public void setSpaceUtilSrcBefore(Float var1) {
      this.spaceUtilSrcBefore = var1;
   }

   public Float getSpaceUtilDstBefore() {
      return this.spaceUtilDstBefore;
   }

   public void setSpaceUtilDstBefore(Float var1) {
      this.spaceUtilDstBefore = var1;
   }

   public Float getSpaceUtilSrcAfter() {
      return this.spaceUtilSrcAfter;
   }

   public void setSpaceUtilSrcAfter(Float var1) {
      this.spaceUtilSrcAfter = var1;
   }

   public Float getSpaceUtilDstAfter() {
      return this.spaceUtilDstAfter;
   }

   public void setSpaceUtilDstAfter(Float var1) {
      this.spaceUtilDstAfter = var1;
   }

   public Float getIoLatencySrcBefore() {
      return this.ioLatencySrcBefore;
   }

   public void setIoLatencySrcBefore(Float var1) {
      this.ioLatencySrcBefore = var1;
   }

   public Float getIoLatencyDstBefore() {
      return this.ioLatencyDstBefore;
   }

   public void setIoLatencyDstBefore(Float var1) {
      this.ioLatencyDstBefore = var1;
   }
}

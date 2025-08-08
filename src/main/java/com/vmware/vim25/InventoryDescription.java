package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InventoryDescription",
   propOrder = {"numHosts", "numVirtualMachines", "numResourcePools", "numClusters", "numCpuDev", "numNetDev", "numDiskDev", "numvCpuDev", "numvNetDev", "numvDiskDev"}
)
public class InventoryDescription extends DynamicData {
   protected int numHosts;
   protected int numVirtualMachines;
   protected Integer numResourcePools;
   protected Integer numClusters;
   protected Integer numCpuDev;
   protected Integer numNetDev;
   protected Integer numDiskDev;
   protected Integer numvCpuDev;
   protected Integer numvNetDev;
   protected Integer numvDiskDev;

   public int getNumHosts() {
      return this.numHosts;
   }

   public void setNumHosts(int var1) {
      this.numHosts = var1;
   }

   public int getNumVirtualMachines() {
      return this.numVirtualMachines;
   }

   public void setNumVirtualMachines(int var1) {
      this.numVirtualMachines = var1;
   }

   public Integer getNumResourcePools() {
      return this.numResourcePools;
   }

   public void setNumResourcePools(Integer var1) {
      this.numResourcePools = var1;
   }

   public Integer getNumClusters() {
      return this.numClusters;
   }

   public void setNumClusters(Integer var1) {
      this.numClusters = var1;
   }

   public Integer getNumCpuDev() {
      return this.numCpuDev;
   }

   public void setNumCpuDev(Integer var1) {
      this.numCpuDev = var1;
   }

   public Integer getNumNetDev() {
      return this.numNetDev;
   }

   public void setNumNetDev(Integer var1) {
      this.numNetDev = var1;
   }

   public Integer getNumDiskDev() {
      return this.numDiskDev;
   }

   public void setNumDiskDev(Integer var1) {
      this.numDiskDev = var1;
   }

   public Integer getNumvCpuDev() {
      return this.numvCpuDev;
   }

   public void setNumvCpuDev(Integer var1) {
      this.numvCpuDev = var1;
   }

   public Integer getNumvNetDev() {
      return this.numvNetDev;
   }

   public void setNumvNetDev(Integer var1) {
      this.numvNetDev = var1;
   }

   public Integer getNumvDiskDev() {
      return this.numvDiskDev;
   }

   public void setNumvDiskDev(Integer var1) {
      this.numvDiskDev = var1;
   }
}

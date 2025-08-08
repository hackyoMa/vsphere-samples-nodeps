package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResourcePoolQuickStats",
   propOrder = {"overallCpuUsage", "overallCpuDemand", "guestMemoryUsage", "hostMemoryUsage", "distributedCpuEntitlement", "distributedMemoryEntitlement", "staticCpuEntitlement", "staticMemoryEntitlement", "privateMemory", "sharedMemory", "swappedMemory", "balloonedMemory", "overheadMemory", "consumedOverheadMemory", "compressedMemory"}
)
public class ResourcePoolQuickStats extends DynamicData {
   protected Long overallCpuUsage;
   protected Long overallCpuDemand;
   protected Long guestMemoryUsage;
   protected Long hostMemoryUsage;
   protected Long distributedCpuEntitlement;
   protected Long distributedMemoryEntitlement;
   protected Integer staticCpuEntitlement;
   protected Integer staticMemoryEntitlement;
   protected Long privateMemory;
   protected Long sharedMemory;
   protected Long swappedMemory;
   protected Long balloonedMemory;
   protected Long overheadMemory;
   protected Long consumedOverheadMemory;
   protected Long compressedMemory;

   public Long getOverallCpuUsage() {
      return this.overallCpuUsage;
   }

   public void setOverallCpuUsage(Long var1) {
      this.overallCpuUsage = var1;
   }

   public Long getOverallCpuDemand() {
      return this.overallCpuDemand;
   }

   public void setOverallCpuDemand(Long var1) {
      this.overallCpuDemand = var1;
   }

   public Long getGuestMemoryUsage() {
      return this.guestMemoryUsage;
   }

   public void setGuestMemoryUsage(Long var1) {
      this.guestMemoryUsage = var1;
   }

   public Long getHostMemoryUsage() {
      return this.hostMemoryUsage;
   }

   public void setHostMemoryUsage(Long var1) {
      this.hostMemoryUsage = var1;
   }

   public Long getDistributedCpuEntitlement() {
      return this.distributedCpuEntitlement;
   }

   public void setDistributedCpuEntitlement(Long var1) {
      this.distributedCpuEntitlement = var1;
   }

   public Long getDistributedMemoryEntitlement() {
      return this.distributedMemoryEntitlement;
   }

   public void setDistributedMemoryEntitlement(Long var1) {
      this.distributedMemoryEntitlement = var1;
   }

   public Integer getStaticCpuEntitlement() {
      return this.staticCpuEntitlement;
   }

   public void setStaticCpuEntitlement(Integer var1) {
      this.staticCpuEntitlement = var1;
   }

   public Integer getStaticMemoryEntitlement() {
      return this.staticMemoryEntitlement;
   }

   public void setStaticMemoryEntitlement(Integer var1) {
      this.staticMemoryEntitlement = var1;
   }

   public Long getPrivateMemory() {
      return this.privateMemory;
   }

   public void setPrivateMemory(Long var1) {
      this.privateMemory = var1;
   }

   public Long getSharedMemory() {
      return this.sharedMemory;
   }

   public void setSharedMemory(Long var1) {
      this.sharedMemory = var1;
   }

   public Long getSwappedMemory() {
      return this.swappedMemory;
   }

   public void setSwappedMemory(Long var1) {
      this.swappedMemory = var1;
   }

   public Long getBalloonedMemory() {
      return this.balloonedMemory;
   }

   public void setBalloonedMemory(Long var1) {
      this.balloonedMemory = var1;
   }

   public Long getOverheadMemory() {
      return this.overheadMemory;
   }

   public void setOverheadMemory(Long var1) {
      this.overheadMemory = var1;
   }

   public Long getConsumedOverheadMemory() {
      return this.consumedOverheadMemory;
   }

   public void setConsumedOverheadMemory(Long var1) {
      this.consumedOverheadMemory = var1;
   }

   public Long getCompressedMemory() {
      return this.compressedMemory;
   }

   public void setCompressedMemory(Long var1) {
      this.compressedMemory = var1;
   }
}

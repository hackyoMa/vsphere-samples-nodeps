package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterResourceUsageSummary",
   propOrder = {"cpuUsedMHz", "cpuCapacityMHz", "memUsedMB", "memCapacityMB", "pMemAvailableMB", "pMemCapacityMB", "storageUsedMB", "storageCapacityMB"}
)
public class ClusterResourceUsageSummary extends DynamicData {
   protected int cpuUsedMHz;
   protected int cpuCapacityMHz;
   protected int memUsedMB;
   protected int memCapacityMB;
   protected Long pMemAvailableMB;
   protected Long pMemCapacityMB;
   protected long storageUsedMB;
   protected long storageCapacityMB;

   public int getCpuUsedMHz() {
      return this.cpuUsedMHz;
   }

   public void setCpuUsedMHz(int var1) {
      this.cpuUsedMHz = var1;
   }

   public int getCpuCapacityMHz() {
      return this.cpuCapacityMHz;
   }

   public void setCpuCapacityMHz(int var1) {
      this.cpuCapacityMHz = var1;
   }

   public int getMemUsedMB() {
      return this.memUsedMB;
   }

   public void setMemUsedMB(int var1) {
      this.memUsedMB = var1;
   }

   public int getMemCapacityMB() {
      return this.memCapacityMB;
   }

   public void setMemCapacityMB(int var1) {
      this.memCapacityMB = var1;
   }

   public Long getPMemAvailableMB() {
      return this.pMemAvailableMB;
   }

   public void setPMemAvailableMB(Long var1) {
      this.pMemAvailableMB = var1;
   }

   public Long getPMemCapacityMB() {
      return this.pMemCapacityMB;
   }

   public void setPMemCapacityMB(Long var1) {
      this.pMemCapacityMB = var1;
   }

   public long getStorageUsedMB() {
      return this.storageUsedMB;
   }

   public void setStorageUsedMB(long var1) {
      this.storageUsedMB = var1;
   }

   public long getStorageCapacityMB() {
      return this.storageCapacityMB;
   }

   public void setStorageCapacityMB(long var1) {
      this.storageCapacityMB = var1;
   }
}

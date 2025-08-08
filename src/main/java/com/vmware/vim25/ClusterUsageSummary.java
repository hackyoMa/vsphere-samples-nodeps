package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterUsageSummary",
   propOrder = {"totalCpuCapacityMhz", "totalMemCapacityMB", "cpuReservationMhz", "memReservationMB", "poweredOffCpuReservationMhz", "poweredOffMemReservationMB", "cpuDemandMhz", "memDemandMB", "statsGenNumber", "cpuEntitledMhz", "memEntitledMB", "poweredOffVmCount", "totalVmCount"}
)
public class ClusterUsageSummary extends DynamicData {
   protected int totalCpuCapacityMhz;
   protected int totalMemCapacityMB;
   protected int cpuReservationMhz;
   protected int memReservationMB;
   protected Integer poweredOffCpuReservationMhz;
   protected Integer poweredOffMemReservationMB;
   protected int cpuDemandMhz;
   protected int memDemandMB;
   protected long statsGenNumber;
   protected int cpuEntitledMhz;
   protected int memEntitledMB;
   protected int poweredOffVmCount;
   protected int totalVmCount;

   public int getTotalCpuCapacityMhz() {
      return this.totalCpuCapacityMhz;
   }

   public void setTotalCpuCapacityMhz(int var1) {
      this.totalCpuCapacityMhz = var1;
   }

   public int getTotalMemCapacityMB() {
      return this.totalMemCapacityMB;
   }

   public void setTotalMemCapacityMB(int var1) {
      this.totalMemCapacityMB = var1;
   }

   public int getCpuReservationMhz() {
      return this.cpuReservationMhz;
   }

   public void setCpuReservationMhz(int var1) {
      this.cpuReservationMhz = var1;
   }

   public int getMemReservationMB() {
      return this.memReservationMB;
   }

   public void setMemReservationMB(int var1) {
      this.memReservationMB = var1;
   }

   public Integer getPoweredOffCpuReservationMhz() {
      return this.poweredOffCpuReservationMhz;
   }

   public void setPoweredOffCpuReservationMhz(Integer var1) {
      this.poweredOffCpuReservationMhz = var1;
   }

   public Integer getPoweredOffMemReservationMB() {
      return this.poweredOffMemReservationMB;
   }

   public void setPoweredOffMemReservationMB(Integer var1) {
      this.poweredOffMemReservationMB = var1;
   }

   public int getCpuDemandMhz() {
      return this.cpuDemandMhz;
   }

   public void setCpuDemandMhz(int var1) {
      this.cpuDemandMhz = var1;
   }

   public int getMemDemandMB() {
      return this.memDemandMB;
   }

   public void setMemDemandMB(int var1) {
      this.memDemandMB = var1;
   }

   public long getStatsGenNumber() {
      return this.statsGenNumber;
   }

   public void setStatsGenNumber(long var1) {
      this.statsGenNumber = var1;
   }

   public int getCpuEntitledMhz() {
      return this.cpuEntitledMhz;
   }

   public void setCpuEntitledMhz(int var1) {
      this.cpuEntitledMhz = var1;
   }

   public int getMemEntitledMB() {
      return this.memEntitledMB;
   }

   public void setMemEntitledMB(int var1) {
      this.memEntitledMB = var1;
   }

   public int getPoweredOffVmCount() {
      return this.poweredOffVmCount;
   }

   public void setPoweredOffVmCount(int var1) {
      this.poweredOffVmCount = var1;
   }

   public int getTotalVmCount() {
      return this.totalVmCount;
   }

   public void setTotalVmCount(int var1) {
      this.totalVmCount = var1;
   }
}

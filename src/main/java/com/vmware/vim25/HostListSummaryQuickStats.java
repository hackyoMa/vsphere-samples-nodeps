package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostListSummaryQuickStats",
   propOrder = {"overallCpuUsage", "overallMemoryUsage", "distributedCpuFairness", "distributedMemoryFairness", "availablePMemCapacity", "uptime"}
)
public class HostListSummaryQuickStats extends DynamicData {
   protected Integer overallCpuUsage;
   protected Integer overallMemoryUsage;
   protected Integer distributedCpuFairness;
   protected Integer distributedMemoryFairness;
   protected Integer availablePMemCapacity;
   protected Integer uptime;

   public Integer getOverallCpuUsage() {
      return this.overallCpuUsage;
   }

   public void setOverallCpuUsage(Integer var1) {
      this.overallCpuUsage = var1;
   }

   public Integer getOverallMemoryUsage() {
      return this.overallMemoryUsage;
   }

   public void setOverallMemoryUsage(Integer var1) {
      this.overallMemoryUsage = var1;
   }

   public Integer getDistributedCpuFairness() {
      return this.distributedCpuFairness;
   }

   public void setDistributedCpuFairness(Integer var1) {
      this.distributedCpuFairness = var1;
   }

   public Integer getDistributedMemoryFairness() {
      return this.distributedMemoryFairness;
   }

   public void setDistributedMemoryFairness(Integer var1) {
      this.distributedMemoryFairness = var1;
   }

   public Integer getAvailablePMemCapacity() {
      return this.availablePMemCapacity;
   }

   public void setAvailablePMemCapacity(Integer var1) {
      this.availablePMemCapacity = var1;
   }

   public Integer getUptime() {
      return this.uptime;
   }

   public void setUptime(Integer var1) {
      this.uptime = var1;
   }
}

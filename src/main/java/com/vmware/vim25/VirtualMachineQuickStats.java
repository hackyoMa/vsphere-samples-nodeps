package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineQuickStats",
   propOrder = {"overallCpuUsage", "overallCpuDemand", "guestMemoryUsage", "hostMemoryUsage", "guestHeartbeatStatus", "distributedCpuEntitlement", "distributedMemoryEntitlement", "staticCpuEntitlement", "staticMemoryEntitlement", "privateMemory", "sharedMemory", "swappedMemory", "balloonedMemory", "consumedOverheadMemory", "ftLogBandwidth", "ftSecondaryLatency", "ftLatencyStatus", "compressedMemory", "uptimeSeconds", "ssdSwappedMemory"}
)
public class VirtualMachineQuickStats extends DynamicData {
   protected Integer overallCpuUsage;
   protected Integer overallCpuDemand;
   protected Integer guestMemoryUsage;
   protected Integer hostMemoryUsage;
   @XmlElement(
      required = true
   )
   protected ManagedEntityStatus guestHeartbeatStatus;
   protected Integer distributedCpuEntitlement;
   protected Integer distributedMemoryEntitlement;
   protected Integer staticCpuEntitlement;
   protected Integer staticMemoryEntitlement;
   protected Integer privateMemory;
   protected Integer sharedMemory;
   protected Integer swappedMemory;
   protected Integer balloonedMemory;
   protected Integer consumedOverheadMemory;
   protected Integer ftLogBandwidth;
   protected Integer ftSecondaryLatency;
   protected ManagedEntityStatus ftLatencyStatus;
   protected Long compressedMemory;
   protected Integer uptimeSeconds;
   protected Long ssdSwappedMemory;

   public Integer getOverallCpuUsage() {
      return this.overallCpuUsage;
   }

   public void setOverallCpuUsage(Integer var1) {
      this.overallCpuUsage = var1;
   }

   public Integer getOverallCpuDemand() {
      return this.overallCpuDemand;
   }

   public void setOverallCpuDemand(Integer var1) {
      this.overallCpuDemand = var1;
   }

   public Integer getGuestMemoryUsage() {
      return this.guestMemoryUsage;
   }

   public void setGuestMemoryUsage(Integer var1) {
      this.guestMemoryUsage = var1;
   }

   public Integer getHostMemoryUsage() {
      return this.hostMemoryUsage;
   }

   public void setHostMemoryUsage(Integer var1) {
      this.hostMemoryUsage = var1;
   }

   public ManagedEntityStatus getGuestHeartbeatStatus() {
      return this.guestHeartbeatStatus;
   }

   public void setGuestHeartbeatStatus(ManagedEntityStatus var1) {
      this.guestHeartbeatStatus = var1;
   }

   public Integer getDistributedCpuEntitlement() {
      return this.distributedCpuEntitlement;
   }

   public void setDistributedCpuEntitlement(Integer var1) {
      this.distributedCpuEntitlement = var1;
   }

   public Integer getDistributedMemoryEntitlement() {
      return this.distributedMemoryEntitlement;
   }

   public void setDistributedMemoryEntitlement(Integer var1) {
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

   public Integer getPrivateMemory() {
      return this.privateMemory;
   }

   public void setPrivateMemory(Integer var1) {
      this.privateMemory = var1;
   }

   public Integer getSharedMemory() {
      return this.sharedMemory;
   }

   public void setSharedMemory(Integer var1) {
      this.sharedMemory = var1;
   }

   public Integer getSwappedMemory() {
      return this.swappedMemory;
   }

   public void setSwappedMemory(Integer var1) {
      this.swappedMemory = var1;
   }

   public Integer getBalloonedMemory() {
      return this.balloonedMemory;
   }

   public void setBalloonedMemory(Integer var1) {
      this.balloonedMemory = var1;
   }

   public Integer getConsumedOverheadMemory() {
      return this.consumedOverheadMemory;
   }

   public void setConsumedOverheadMemory(Integer var1) {
      this.consumedOverheadMemory = var1;
   }

   public Integer getFtLogBandwidth() {
      return this.ftLogBandwidth;
   }

   public void setFtLogBandwidth(Integer var1) {
      this.ftLogBandwidth = var1;
   }

   public Integer getFtSecondaryLatency() {
      return this.ftSecondaryLatency;
   }

   public void setFtSecondaryLatency(Integer var1) {
      this.ftSecondaryLatency = var1;
   }

   public ManagedEntityStatus getFtLatencyStatus() {
      return this.ftLatencyStatus;
   }

   public void setFtLatencyStatus(ManagedEntityStatus var1) {
      this.ftLatencyStatus = var1;
   }

   public Long getCompressedMemory() {
      return this.compressedMemory;
   }

   public void setCompressedMemory(Long var1) {
      this.compressedMemory = var1;
   }

   public Integer getUptimeSeconds() {
      return this.uptimeSeconds;
   }

   public void setUptimeSeconds(Integer var1) {
      this.uptimeSeconds = var1;
   }

   public Long getSsdSwappedMemory() {
      return this.ssdSwappedMemory;
   }

   public void setSsdSwappedMemory(Long var1) {
      this.ssdSwappedMemory = var1;
   }
}

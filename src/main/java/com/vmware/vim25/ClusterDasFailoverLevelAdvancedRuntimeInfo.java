package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasFailoverLevelAdvancedRuntimeInfo",
   propOrder = {"slotInfo", "totalSlots", "usedSlots", "unreservedSlots", "totalVms", "totalHosts", "totalGoodHosts", "hostSlots", "vmsRequiringMultipleSlots"}
)
public class ClusterDasFailoverLevelAdvancedRuntimeInfo extends ClusterDasAdvancedRuntimeInfo {
   @XmlElement(
      required = true
   )
   protected ClusterDasFailoverLevelAdvancedRuntimeInfoSlotInfo slotInfo;
   protected int totalSlots;
   protected int usedSlots;
   protected int unreservedSlots;
   protected int totalVms;
   protected int totalHosts;
   protected int totalGoodHosts;
   protected List<ClusterDasFailoverLevelAdvancedRuntimeInfoHostSlots> hostSlots;
   protected List<ClusterDasFailoverLevelAdvancedRuntimeInfoVmSlots> vmsRequiringMultipleSlots;

   public ClusterDasFailoverLevelAdvancedRuntimeInfoSlotInfo getSlotInfo() {
      return this.slotInfo;
   }

   public void setSlotInfo(ClusterDasFailoverLevelAdvancedRuntimeInfoSlotInfo var1) {
      this.slotInfo = var1;
   }

   public int getTotalSlots() {
      return this.totalSlots;
   }

   public void setTotalSlots(int var1) {
      this.totalSlots = var1;
   }

   public int getUsedSlots() {
      return this.usedSlots;
   }

   public void setUsedSlots(int var1) {
      this.usedSlots = var1;
   }

   public int getUnreservedSlots() {
      return this.unreservedSlots;
   }

   public void setUnreservedSlots(int var1) {
      this.unreservedSlots = var1;
   }

   public int getTotalVms() {
      return this.totalVms;
   }

   public void setTotalVms(int var1) {
      this.totalVms = var1;
   }

   public int getTotalHosts() {
      return this.totalHosts;
   }

   public void setTotalHosts(int var1) {
      this.totalHosts = var1;
   }

   public int getTotalGoodHosts() {
      return this.totalGoodHosts;
   }

   public void setTotalGoodHosts(int var1) {
      this.totalGoodHosts = var1;
   }

   public List<ClusterDasFailoverLevelAdvancedRuntimeInfoHostSlots> getHostSlots() {
      if (this.hostSlots == null) {
         this.hostSlots = new ArrayList();
      }

      return this.hostSlots;
   }

   public List<ClusterDasFailoverLevelAdvancedRuntimeInfoVmSlots> getVmsRequiringMultipleSlots() {
      if (this.vmsRequiringMultipleSlots == null) {
         this.vmsRequiringMultipleSlots = new ArrayList();
      }

      return this.vmsRequiringMultipleSlots;
   }
}

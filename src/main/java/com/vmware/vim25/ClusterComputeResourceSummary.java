package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterComputeResourceSummary",
   propOrder = {"currentFailoverLevel", "admissionControlInfo", "numVmotions", "targetBalance", "currentBalance", "usageSummary", "currentEVCModeKey", "dasData"}
)
public class ClusterComputeResourceSummary extends ComputeResourceSummary {
   protected int currentFailoverLevel;
   protected ClusterDasAdmissionControlInfo admissionControlInfo;
   protected int numVmotions;
   protected Integer targetBalance;
   protected Integer currentBalance;
   protected ClusterUsageSummary usageSummary;
   protected String currentEVCModeKey;
   protected ClusterDasData dasData;

   public int getCurrentFailoverLevel() {
      return this.currentFailoverLevel;
   }

   public void setCurrentFailoverLevel(int var1) {
      this.currentFailoverLevel = var1;
   }

   public ClusterDasAdmissionControlInfo getAdmissionControlInfo() {
      return this.admissionControlInfo;
   }

   public void setAdmissionControlInfo(ClusterDasAdmissionControlInfo var1) {
      this.admissionControlInfo = var1;
   }

   public int getNumVmotions() {
      return this.numVmotions;
   }

   public void setNumVmotions(int var1) {
      this.numVmotions = var1;
   }

   public Integer getTargetBalance() {
      return this.targetBalance;
   }

   public void setTargetBalance(Integer var1) {
      this.targetBalance = var1;
   }

   public Integer getCurrentBalance() {
      return this.currentBalance;
   }

   public void setCurrentBalance(Integer var1) {
      this.currentBalance = var1;
   }

   public ClusterUsageSummary getUsageSummary() {
      return this.usageSummary;
   }

   public void setUsageSummary(ClusterUsageSummary var1) {
      this.usageSummary = var1;
   }

   public String getCurrentEVCModeKey() {
      return this.currentEVCModeKey;
   }

   public void setCurrentEVCModeKey(String var1) {
      this.currentEVCModeKey = var1;
   }

   public ClusterDasData getDasData() {
      return this.dasData;
   }

   public void setDasData(ClusterDasData var1) {
      this.dasData = var1;
   }
}

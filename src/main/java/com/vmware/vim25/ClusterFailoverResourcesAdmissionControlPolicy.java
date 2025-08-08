package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterFailoverResourcesAdmissionControlPolicy",
   propOrder = {"cpuFailoverResourcesPercent", "memoryFailoverResourcesPercent", "failoverLevel", "autoComputePercentages"}
)
public class ClusterFailoverResourcesAdmissionControlPolicy extends ClusterDasAdmissionControlPolicy {
   protected int cpuFailoverResourcesPercent;
   protected int memoryFailoverResourcesPercent;
   protected Integer failoverLevel;
   protected Boolean autoComputePercentages;

   public int getCpuFailoverResourcesPercent() {
      return this.cpuFailoverResourcesPercent;
   }

   public void setCpuFailoverResourcesPercent(int var1) {
      this.cpuFailoverResourcesPercent = var1;
   }

   public int getMemoryFailoverResourcesPercent() {
      return this.memoryFailoverResourcesPercent;
   }

   public void setMemoryFailoverResourcesPercent(int var1) {
      this.memoryFailoverResourcesPercent = var1;
   }

   public Integer getFailoverLevel() {
      return this.failoverLevel;
   }

   public void setFailoverLevel(Integer var1) {
      this.failoverLevel = var1;
   }

   public Boolean isAutoComputePercentages() {
      return this.autoComputePercentages;
   }

   public void setAutoComputePercentages(Boolean var1) {
      this.autoComputePercentages = var1;
   }
}

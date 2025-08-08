package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasFailoverLevelAdvancedRuntimeInfoSlotInfo",
   propOrder = {"numVcpus", "cpuMHz", "memoryMB"}
)
public class ClusterDasFailoverLevelAdvancedRuntimeInfoSlotInfo extends DynamicData {
   protected int numVcpus;
   protected int cpuMHz;
   protected int memoryMB;

   public int getNumVcpus() {
      return this.numVcpus;
   }

   public void setNumVcpus(int var1) {
      this.numVcpus = var1;
   }

   public int getCpuMHz() {
      return this.cpuMHz;
   }

   public void setCpuMHz(int var1) {
      this.cpuMHz = var1;
   }

   public int getMemoryMB() {
      return this.memoryMB;
   }

   public void setMemoryMB(int var1) {
      this.memoryMB = var1;
   }
}

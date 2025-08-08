package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ComputeResourceSummary",
   propOrder = {"totalCpu", "totalMemory", "numCpuCores", "numCpuThreads", "effectiveCpu", "effectiveMemory", "numHosts", "numEffectiveHosts", "overallStatus"}
)
@XmlSeeAlso({ClusterComputeResourceSummary.class})
public class ComputeResourceSummary extends DynamicData {
   protected int totalCpu;
   protected long totalMemory;
   protected short numCpuCores;
   protected short numCpuThreads;
   protected int effectiveCpu;
   protected long effectiveMemory;
   protected int numHosts;
   protected int numEffectiveHosts;
   @XmlElement(
      required = true
   )
   protected ManagedEntityStatus overallStatus;

   public int getTotalCpu() {
      return this.totalCpu;
   }

   public void setTotalCpu(int var1) {
      this.totalCpu = var1;
   }

   public long getTotalMemory() {
      return this.totalMemory;
   }

   public void setTotalMemory(long var1) {
      this.totalMemory = var1;
   }

   public short getNumCpuCores() {
      return this.numCpuCores;
   }

   public void setNumCpuCores(short var1) {
      this.numCpuCores = var1;
   }

   public short getNumCpuThreads() {
      return this.numCpuThreads;
   }

   public void setNumCpuThreads(short var1) {
      this.numCpuThreads = var1;
   }

   public int getEffectiveCpu() {
      return this.effectiveCpu;
   }

   public void setEffectiveCpu(int var1) {
      this.effectiveCpu = var1;
   }

   public long getEffectiveMemory() {
      return this.effectiveMemory;
   }

   public void setEffectiveMemory(long var1) {
      this.effectiveMemory = var1;
   }

   public int getNumHosts() {
      return this.numHosts;
   }

   public void setNumHosts(int var1) {
      this.numHosts = var1;
   }

   public int getNumEffectiveHosts() {
      return this.numEffectiveHosts;
   }

   public void setNumEffectiveHosts(int var1) {
      this.numEffectiveHosts = var1;
   }

   public ManagedEntityStatus getOverallStatus() {
      return this.overallStatus;
   }

   public void setOverallStatus(ManagedEntityStatus var1) {
      this.overallStatus = var1;
   }
}

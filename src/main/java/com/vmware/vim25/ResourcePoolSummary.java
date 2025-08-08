package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResourcePoolSummary",
   propOrder = {"name", "config", "runtime", "quickStats", "configuredMemoryMB"}
)
@XmlSeeAlso({VirtualAppSummary.class})
public class ResourcePoolSummary extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected ResourceConfigSpec config;
   @XmlElement(
      required = true
   )
   protected ResourcePoolRuntimeInfo runtime;
   protected ResourcePoolQuickStats quickStats;
   protected Integer configuredMemoryMB;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public ResourceConfigSpec getConfig() {
      return this.config;
   }

   public void setConfig(ResourceConfigSpec var1) {
      this.config = var1;
   }

   public ResourcePoolRuntimeInfo getRuntime() {
      return this.runtime;
   }

   public void setRuntime(ResourcePoolRuntimeInfo var1) {
      this.runtime = var1;
   }

   public ResourcePoolQuickStats getQuickStats() {
      return this.quickStats;
   }

   public void setQuickStats(ResourcePoolQuickStats var1) {
      this.quickStats = var1;
   }

   public Integer getConfiguredMemoryMB() {
      return this.configuredMemoryMB;
   }

   public void setConfiguredMemoryMB(Integer var1) {
      this.configuredMemoryMB = var1;
   }
}

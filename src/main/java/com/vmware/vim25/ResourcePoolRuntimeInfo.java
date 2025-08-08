package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResourcePoolRuntimeInfo",
   propOrder = {"memory", "cpu", "overallStatus"}
)
public class ResourcePoolRuntimeInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ResourcePoolResourceUsage memory;
   @XmlElement(
      required = true
   )
   protected ResourcePoolResourceUsage cpu;
   @XmlElement(
      required = true
   )
   protected ManagedEntityStatus overallStatus;

   public ResourcePoolResourceUsage getMemory() {
      return this.memory;
   }

   public void setMemory(ResourcePoolResourceUsage var1) {
      this.memory = var1;
   }

   public ResourcePoolResourceUsage getCpu() {
      return this.cpu;
   }

   public void setCpu(ResourcePoolResourceUsage var1) {
      this.cpu = var1;
   }

   public ManagedEntityStatus getOverallStatus() {
      return this.overallStatus;
   }

   public void setOverallStatus(ManagedEntityStatus var1) {
      this.overallStatus = var1;
   }
}

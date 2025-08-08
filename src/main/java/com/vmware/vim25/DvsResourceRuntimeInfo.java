package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsResourceRuntimeInfo",
   propOrder = {"capacity", "usage", "available", "allocatedResource", "vmVnicNetworkResourcePoolRuntime"}
)
public class DvsResourceRuntimeInfo extends DynamicData {
   protected Integer capacity;
   protected Integer usage;
   protected Integer available;
   protected List<DvsVnicAllocatedResource> allocatedResource;
   protected List<DvsVmVnicNetworkResourcePoolRuntimeInfo> vmVnicNetworkResourcePoolRuntime;

   public Integer getCapacity() {
      return this.capacity;
   }

   public void setCapacity(Integer var1) {
      this.capacity = var1;
   }

   public Integer getUsage() {
      return this.usage;
   }

   public void setUsage(Integer var1) {
      this.usage = var1;
   }

   public Integer getAvailable() {
      return this.available;
   }

   public void setAvailable(Integer var1) {
      this.available = var1;
   }

   public List<DvsVnicAllocatedResource> getAllocatedResource() {
      if (this.allocatedResource == null) {
         this.allocatedResource = new ArrayList();
      }

      return this.allocatedResource;
   }

   public List<DvsVmVnicNetworkResourcePoolRuntimeInfo> getVmVnicNetworkResourcePoolRuntime() {
      if (this.vmVnicNetworkResourcePoolRuntime == null) {
         this.vmVnicNetworkResourcePoolRuntime = new ArrayList();
      }

      return this.vmVnicNetworkResourcePoolRuntime;
   }
}

package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsVmVnicNetworkResourcePoolRuntimeInfo",
   propOrder = {"key", "name", "capacity", "usage", "available", "status", "allocatedResource"}
)
public class DvsVmVnicNetworkResourcePoolRuntimeInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   protected String name;
   protected Integer capacity;
   protected Integer usage;
   protected Integer available;
   @XmlElement(
      required = true
   )
   protected String status;
   protected List<DvsVnicAllocatedResource> allocatedResource;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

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

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String var1) {
      this.status = var1;
   }

   public List<DvsVnicAllocatedResource> getAllocatedResource() {
      if (this.allocatedResource == null) {
         this.allocatedResource = new ArrayList();
      }

      return this.allocatedResource;
   }
}

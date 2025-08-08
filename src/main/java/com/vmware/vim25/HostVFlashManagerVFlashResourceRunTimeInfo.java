package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVFlashManagerVFlashResourceRunTimeInfo",
   propOrder = {"usage", "capacity", "accessible", "capacityForVmCache", "freeForVmCache"}
)
public class HostVFlashManagerVFlashResourceRunTimeInfo extends DynamicData {
   protected long usage;
   protected long capacity;
   protected boolean accessible;
   protected long capacityForVmCache;
   protected long freeForVmCache;

   public long getUsage() {
      return this.usage;
   }

   public void setUsage(long var1) {
      this.usage = var1;
   }

   public long getCapacity() {
      return this.capacity;
   }

   public void setCapacity(long var1) {
      this.capacity = var1;
   }

   public boolean isAccessible() {
      return this.accessible;
   }

   public void setAccessible(boolean var1) {
      this.accessible = var1;
   }

   public long getCapacityForVmCache() {
      return this.capacityForVmCache;
   }

   public void setCapacityForVmCache(long var1) {
      this.capacityForVmCache = var1;
   }

   public long getFreeForVmCache() {
      return this.freeForVmCache;
   }

   public void setFreeForVmCache(long var1) {
      this.freeForVmCache = var1;
   }
}

package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NvdimmDimmInfo",
   propOrder = {"dimmHandle", "healthInfo", "totalCapacity", "persistentCapacity", "availablePersistentCapacity", "volatileCapacity", "availableVolatileCapacity", "blockCapacity", "regionInfo", "representationString"}
)
public class NvdimmDimmInfo extends DynamicData {
   protected int dimmHandle;
   @XmlElement(
      required = true
   )
   protected NvdimmHealthInfo healthInfo;
   protected long totalCapacity;
   protected long persistentCapacity;
   protected long availablePersistentCapacity;
   protected long volatileCapacity;
   protected long availableVolatileCapacity;
   protected long blockCapacity;
   protected List<NvdimmRegionInfo> regionInfo;
   @XmlElement(
      required = true
   )
   protected String representationString;

   public int getDimmHandle() {
      return this.dimmHandle;
   }

   public void setDimmHandle(int var1) {
      this.dimmHandle = var1;
   }

   public NvdimmHealthInfo getHealthInfo() {
      return this.healthInfo;
   }

   public void setHealthInfo(NvdimmHealthInfo var1) {
      this.healthInfo = var1;
   }

   public long getTotalCapacity() {
      return this.totalCapacity;
   }

   public void setTotalCapacity(long var1) {
      this.totalCapacity = var1;
   }

   public long getPersistentCapacity() {
      return this.persistentCapacity;
   }

   public void setPersistentCapacity(long var1) {
      this.persistentCapacity = var1;
   }

   public long getAvailablePersistentCapacity() {
      return this.availablePersistentCapacity;
   }

   public void setAvailablePersistentCapacity(long var1) {
      this.availablePersistentCapacity = var1;
   }

   public long getVolatileCapacity() {
      return this.volatileCapacity;
   }

   public void setVolatileCapacity(long var1) {
      this.volatileCapacity = var1;
   }

   public long getAvailableVolatileCapacity() {
      return this.availableVolatileCapacity;
   }

   public void setAvailableVolatileCapacity(long var1) {
      this.availableVolatileCapacity = var1;
   }

   public long getBlockCapacity() {
      return this.blockCapacity;
   }

   public void setBlockCapacity(long var1) {
      this.blockCapacity = var1;
   }

   public List<NvdimmRegionInfo> getRegionInfo() {
      if (this.regionInfo == null) {
         this.regionInfo = new ArrayList();
      }

      return this.regionInfo;
   }

   public String getRepresentationString() {
      return this.representationString;
   }

   public void setRepresentationString(String var1) {
      this.representationString = var1;
   }
}

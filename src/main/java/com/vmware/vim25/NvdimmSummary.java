package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NvdimmSummary",
   propOrder = {"numDimms", "healthStatus", "totalCapacity", "persistentCapacity", "blockCapacity", "availableCapacity", "numInterleavesets", "numNamespaces"}
)
public class NvdimmSummary extends DynamicData {
   protected int numDimms;
   @XmlElement(
      required = true
   )
   protected String healthStatus;
   protected long totalCapacity;
   protected long persistentCapacity;
   protected long blockCapacity;
   protected long availableCapacity;
   protected int numInterleavesets;
   protected int numNamespaces;

   public int getNumDimms() {
      return this.numDimms;
   }

   public void setNumDimms(int var1) {
      this.numDimms = var1;
   }

   public String getHealthStatus() {
      return this.healthStatus;
   }

   public void setHealthStatus(String var1) {
      this.healthStatus = var1;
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

   public long getBlockCapacity() {
      return this.blockCapacity;
   }

   public void setBlockCapacity(long var1) {
      this.blockCapacity = var1;
   }

   public long getAvailableCapacity() {
      return this.availableCapacity;
   }

   public void setAvailableCapacity(long var1) {
      this.availableCapacity = var1;
   }

   public int getNumInterleavesets() {
      return this.numInterleavesets;
   }

   public void setNumInterleavesets(int var1) {
      this.numInterleavesets = var1;
   }

   public int getNumNamespaces() {
      return this.numNamespaces;
   }

   public void setNumNamespaces(int var1) {
      this.numNamespaces = var1;
   }
}

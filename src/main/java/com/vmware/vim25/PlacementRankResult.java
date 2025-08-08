package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PlacementRankResult",
   propOrder = {"key", "candidate", "reservedSpaceMB", "usedSpaceMB", "totalSpaceMB", "utilization", "faults"}
)
public class PlacementRankResult extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference candidate;
   protected long reservedSpaceMB;
   protected long usedSpaceMB;
   protected long totalSpaceMB;
   protected double utilization;
   protected List<LocalizedMethodFault> faults;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public ManagedObjectReference getCandidate() {
      return this.candidate;
   }

   public void setCandidate(ManagedObjectReference var1) {
      this.candidate = var1;
   }

   public long getReservedSpaceMB() {
      return this.reservedSpaceMB;
   }

   public void setReservedSpaceMB(long var1) {
      this.reservedSpaceMB = var1;
   }

   public long getUsedSpaceMB() {
      return this.usedSpaceMB;
   }

   public void setUsedSpaceMB(long var1) {
      this.usedSpaceMB = var1;
   }

   public long getTotalSpaceMB() {
      return this.totalSpaceMB;
   }

   public void setTotalSpaceMB(long var1) {
      this.totalSpaceMB = var1;
   }

   public double getUtilization() {
      return this.utilization;
   }

   public void setUtilization(double var1) {
      this.utilization = var1;
   }

   public List<LocalizedMethodFault> getFaults() {
      if (this.faults == null) {
         this.faults = new ArrayList();
      }

      return this.faults;
   }
}

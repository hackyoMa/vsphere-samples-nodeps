package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResourcePoolResourceUsage",
   propOrder = {"reservationUsed", "reservationUsedForVm", "unreservedForPool", "unreservedForVm", "overallUsage", "maxUsage"}
)
public class ResourcePoolResourceUsage extends DynamicData {
   protected long reservationUsed;
   protected long reservationUsedForVm;
   protected long unreservedForPool;
   protected long unreservedForVm;
   protected long overallUsage;
   protected long maxUsage;

   public long getReservationUsed() {
      return this.reservationUsed;
   }

   public void setReservationUsed(long var1) {
      this.reservationUsed = var1;
   }

   public long getReservationUsedForVm() {
      return this.reservationUsedForVm;
   }

   public void setReservationUsedForVm(long var1) {
      this.reservationUsedForVm = var1;
   }

   public long getUnreservedForPool() {
      return this.unreservedForPool;
   }

   public void setUnreservedForPool(long var1) {
      this.unreservedForPool = var1;
   }

   public long getUnreservedForVm() {
      return this.unreservedForVm;
   }

   public void setUnreservedForVm(long var1) {
      this.unreservedForVm = var1;
   }

   public long getOverallUsage() {
      return this.overallUsage;
   }

   public void setOverallUsage(long var1) {
      this.overallUsage = var1;
   }

   public long getMaxUsage() {
      return this.maxUsage;
   }

   public void setMaxUsage(long var1) {
      this.maxUsage = var1;
   }
}

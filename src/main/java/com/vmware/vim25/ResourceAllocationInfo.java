package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResourceAllocationInfo",
   propOrder = {"reservation", "expandableReservation", "limit", "shares", "overheadLimit"}
)
public class ResourceAllocationInfo extends DynamicData {
   protected Long reservation;
   protected Boolean expandableReservation;
   protected Long limit;
   protected SharesInfo shares;
   protected Long overheadLimit;

   public Long getReservation() {
      return this.reservation;
   }

   public void setReservation(Long var1) {
      this.reservation = var1;
   }

   public Boolean isExpandableReservation() {
      return this.expandableReservation;
   }

   public void setExpandableReservation(Boolean var1) {
      this.expandableReservation = var1;
   }

   public Long getLimit() {
      return this.limit;
   }

   public void setLimit(Long var1) {
      this.limit = var1;
   }

   public SharesInfo getShares() {
      return this.shares;
   }

   public void setShares(SharesInfo var1) {
      this.shares = var1;
   }

   public Long getOverheadLimit() {
      return this.overheadLimit;
   }

   public void setOverheadLimit(Long var1) {
      this.overheadLimit = var1;
   }
}

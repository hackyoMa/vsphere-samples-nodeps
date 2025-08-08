package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageIOAllocationInfo",
   propOrder = {"limit", "shares", "reservation"}
)
public class StorageIOAllocationInfo extends DynamicData {
   protected Long limit;
   protected SharesInfo shares;
   protected Integer reservation;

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

   public Integer getReservation() {
      return this.reservation;
   }

   public void setReservation(Integer var1) {
      this.reservation = var1;
   }
}

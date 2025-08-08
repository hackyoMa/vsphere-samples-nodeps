package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualEthernetCardResourceAllocation",
   propOrder = {"reservation", "share", "limit"}
)
public class VirtualEthernetCardResourceAllocation extends DynamicData {
   protected Long reservation;
   @XmlElement(
      required = true
   )
   protected SharesInfo share;
   protected Long limit;

   public Long getReservation() {
      return this.reservation;
   }

   public void setReservation(Long var1) {
      this.reservation = var1;
   }

   public SharesInfo getShare() {
      return this.share;
   }

   public void setShare(SharesInfo var1) {
      this.share = var1;
   }

   public Long getLimit() {
      return this.limit;
   }

   public void setLimit(Long var1) {
      this.limit = var1;
   }
}

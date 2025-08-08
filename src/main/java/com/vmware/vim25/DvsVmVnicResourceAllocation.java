package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsVmVnicResourceAllocation",
   propOrder = {"reservationQuota"}
)
public class DvsVmVnicResourceAllocation extends DynamicData {
   protected Long reservationQuota;

   public Long getReservationQuota() {
      return this.reservationQuota;
   }

   public void setReservationQuota(Long var1) {
      this.reservationQuota = var1;
   }
}

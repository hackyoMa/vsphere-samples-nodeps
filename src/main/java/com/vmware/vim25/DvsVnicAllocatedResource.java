package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsVnicAllocatedResource",
   propOrder = {"vm", "vnicKey", "reservation"}
)
public class DvsVnicAllocatedResource extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected String vnicKey;
   protected Long reservation;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public String getVnicKey() {
      return this.vnicKey;
   }

   public void setVnicKey(String var1) {
      this.vnicKey = var1;
   }

   public Long getReservation() {
      return this.reservation;
   }

   public void setReservation(Long var1) {
      this.reservation = var1;
   }
}

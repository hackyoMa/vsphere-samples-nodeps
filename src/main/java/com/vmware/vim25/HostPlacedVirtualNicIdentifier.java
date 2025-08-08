package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPlacedVirtualNicIdentifier",
   propOrder = {"vm", "vnicKey", "reservation"}
)
public class HostPlacedVirtualNicIdentifier extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected String vnicKey;
   protected Integer reservation;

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

   public Integer getReservation() {
      return this.reservation;
   }

   public void setReservation(Integer var1) {
      this.reservation = var1;
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineConfigInfoOverheadInfo",
   propOrder = {"initialMemoryReservation", "initialSwapReservation"}
)
public class VirtualMachineConfigInfoOverheadInfo extends DynamicData {
   protected Long initialMemoryReservation;
   protected Long initialSwapReservation;

   public Long getInitialMemoryReservation() {
      return this.initialMemoryReservation;
   }

   public void setInitialMemoryReservation(Long var1) {
      this.initialMemoryReservation = var1;
   }

   public Long getInitialSwapReservation() {
      return this.initialSwapReservation;
   }

   public void setInitialSwapReservation(Long var1) {
      this.initialSwapReservation = var1;
   }
}

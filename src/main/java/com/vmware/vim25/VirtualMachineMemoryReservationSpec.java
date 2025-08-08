package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineMemoryReservationSpec",
   propOrder = {"virtualMachineReserved", "allocationPolicy"}
)
public class VirtualMachineMemoryReservationSpec extends DynamicData {
   protected Long virtualMachineReserved;
   protected String allocationPolicy;

   public Long getVirtualMachineReserved() {
      return this.virtualMachineReserved;
   }

   public void setVirtualMachineReserved(Long var1) {
      this.virtualMachineReserved = var1;
   }

   public String getAllocationPolicy() {
      return this.allocationPolicy;
   }

   public void setAllocationPolicy(String var1) {
      this.allocationPolicy = var1;
   }
}

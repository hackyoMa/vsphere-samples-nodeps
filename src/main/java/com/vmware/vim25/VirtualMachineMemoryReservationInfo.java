package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineMemoryReservationInfo",
   propOrder = {"virtualMachineMin", "virtualMachineMax", "virtualMachineReserved", "allocationPolicy"}
)
public class VirtualMachineMemoryReservationInfo extends DynamicData {
   protected long virtualMachineMin;
   protected long virtualMachineMax;
   protected long virtualMachineReserved;
   @XmlElement(
      required = true
   )
   protected String allocationPolicy;

   public long getVirtualMachineMin() {
      return this.virtualMachineMin;
   }

   public void setVirtualMachineMin(long var1) {
      this.virtualMachineMin = var1;
   }

   public long getVirtualMachineMax() {
      return this.virtualMachineMax;
   }

   public void setVirtualMachineMax(long var1) {
      this.virtualMachineMax = var1;
   }

   public long getVirtualMachineReserved() {
      return this.virtualMachineReserved;
   }

   public void setVirtualMachineReserved(long var1) {
      this.virtualMachineReserved = var1;
   }

   public String getAllocationPolicy() {
      return this.allocationPolicy;
   }

   public void setAllocationPolicy(String var1) {
      this.allocationPolicy = var1;
   }
}

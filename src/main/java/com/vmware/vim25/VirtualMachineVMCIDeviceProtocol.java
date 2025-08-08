package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineVMCIDeviceProtocol"
)
@XmlEnum
public enum VirtualMachineVMCIDeviceProtocol {
   @XmlEnumValue("hypervisor")
   HYPERVISOR("hypervisor"),
   @XmlEnumValue("doorbell")
   DOORBELL("doorbell"),
   @XmlEnumValue("queuepair")
   QUEUEPAIR("queuepair"),
   @XmlEnumValue("datagram")
   DATAGRAM("datagram"),
   @XmlEnumValue("stream")
   STREAM("stream"),
   @XmlEnumValue("anyProtocol")
   ANY_PROTOCOL("anyProtocol");

   private final String value;

   private VirtualMachineVMCIDeviceProtocol(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineVMCIDeviceProtocol fromValue(String var0) {
      VirtualMachineVMCIDeviceProtocol[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineVMCIDeviceProtocol var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

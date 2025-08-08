package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineVMCIDeviceDirection"
)
@XmlEnum
public enum VirtualMachineVMCIDeviceDirection {
   @XmlEnumValue("guest")
   GUEST("guest"),
   @XmlEnumValue("host")
   HOST("host"),
   @XmlEnumValue("anyDirection")
   ANY_DIRECTION("anyDirection");

   private final String value;

   private VirtualMachineVMCIDeviceDirection(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineVMCIDeviceDirection fromValue(String var0) {
      VirtualMachineVMCIDeviceDirection[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineVMCIDeviceDirection var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

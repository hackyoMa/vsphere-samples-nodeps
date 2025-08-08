package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineUsbInfoSpeed"
)
@XmlEnum
public enum VirtualMachineUsbInfoSpeed {
   @XmlEnumValue("low")
   LOW("low"),
   @XmlEnumValue("full")
   FULL("full"),
   @XmlEnumValue("high")
   HIGH("high"),
   @XmlEnumValue("superSpeed")
   SUPER_SPEED("superSpeed"),
   @XmlEnumValue("unknownSpeed")
   UNKNOWN_SPEED("unknownSpeed");

   private final String value;

   private VirtualMachineUsbInfoSpeed(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineUsbInfoSpeed fromValue(String var0) {
      VirtualMachineUsbInfoSpeed[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineUsbInfoSpeed var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineMemoryAllocationPolicy"
)
@XmlEnum
public enum VirtualMachineMemoryAllocationPolicy {
   @XmlEnumValue("swapNone")
   SWAP_NONE("swapNone"),
   @XmlEnumValue("swapSome")
   SWAP_SOME("swapSome"),
   @XmlEnumValue("swapMost")
   SWAP_MOST("swapMost");

   private final String value;

   private VirtualMachineMemoryAllocationPolicy(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineMemoryAllocationPolicy fromValue(String var0) {
      VirtualMachineMemoryAllocationPolicy[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineMemoryAllocationPolicy var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

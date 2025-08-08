package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineFlagInfoVirtualMmuUsage"
)
@XmlEnum
public enum VirtualMachineFlagInfoVirtualMmuUsage {
   @XmlEnumValue("automatic")
   AUTOMATIC("automatic"),
   @XmlEnumValue("on")
   ON("on"),
   @XmlEnumValue("off")
   OFF("off");

   private final String value;

   private VirtualMachineFlagInfoVirtualMmuUsage(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineFlagInfoVirtualMmuUsage fromValue(String var0) {
      VirtualMachineFlagInfoVirtualMmuUsage[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineFlagInfoVirtualMmuUsage var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

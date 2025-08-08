package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachinePowerOffBehavior"
)
@XmlEnum
public enum VirtualMachinePowerOffBehavior {
   @XmlEnumValue("powerOff")
   POWER_OFF("powerOff"),
   @XmlEnumValue("revert")
   REVERT("revert"),
   @XmlEnumValue("prompt")
   PROMPT("prompt"),
   @XmlEnumValue("take")
   TAKE("take");

   private final String value;

   private VirtualMachinePowerOffBehavior(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachinePowerOffBehavior fromValue(String var0) {
      VirtualMachinePowerOffBehavior[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachinePowerOffBehavior var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "CustomizationSysprepRebootOption"
)
@XmlEnum
public enum CustomizationSysprepRebootOption {
   @XmlEnumValue("reboot")
   REBOOT("reboot"),
   @XmlEnumValue("noreboot")
   NOREBOOT("noreboot"),
   @XmlEnumValue("shutdown")
   SHUTDOWN("shutdown");

   private final String value;

   private CustomizationSysprepRebootOption(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static CustomizationSysprepRebootOption fromValue(String var0) {
      CustomizationSysprepRebootOption[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         CustomizationSysprepRebootOption var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

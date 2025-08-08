package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ScheduledHardwareUpgradeInfoHardwareUpgradeStatus"
)
@XmlEnum
public enum ScheduledHardwareUpgradeInfoHardwareUpgradeStatus {
   @XmlEnumValue("none")
   NONE("none"),
   @XmlEnumValue("pending")
   PENDING("pending"),
   @XmlEnumValue("success")
   SUCCESS("success"),
   @XmlEnumValue("failed")
   FAILED("failed");

   private final String value;

   private ScheduledHardwareUpgradeInfoHardwareUpgradeStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ScheduledHardwareUpgradeInfoHardwareUpgradeStatus fromValue(String var0) {
      ScheduledHardwareUpgradeInfoHardwareUpgradeStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ScheduledHardwareUpgradeInfoHardwareUpgradeStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

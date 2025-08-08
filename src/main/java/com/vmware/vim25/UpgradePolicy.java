package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "UpgradePolicy"
)
@XmlEnum
public enum UpgradePolicy {
   @XmlEnumValue("manual")
   MANUAL("manual"),
   @XmlEnumValue("upgradeAtPowerCycle")
   UPGRADE_AT_POWER_CYCLE("upgradeAtPowerCycle");

   private final String value;

   private UpgradePolicy(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static UpgradePolicy fromValue(String var0) {
      UpgradePolicy[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         UpgradePolicy var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

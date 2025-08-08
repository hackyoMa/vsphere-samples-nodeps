package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "PlacementAffinityRuleRuleType"
)
@XmlEnum
public enum PlacementAffinityRuleRuleType {
   @XmlEnumValue("affinity")
   AFFINITY("affinity"),
   @XmlEnumValue("antiAffinity")
   ANTI_AFFINITY("antiAffinity"),
   @XmlEnumValue("softAffinity")
   SOFT_AFFINITY("softAffinity"),
   @XmlEnumValue("softAntiAffinity")
   SOFT_ANTI_AFFINITY("softAntiAffinity");

   private final String value;

   private PlacementAffinityRuleRuleType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static PlacementAffinityRuleRuleType fromValue(String var0) {
      PlacementAffinityRuleRuleType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         PlacementAffinityRuleRuleType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

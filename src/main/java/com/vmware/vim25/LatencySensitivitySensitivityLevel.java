package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "LatencySensitivitySensitivityLevel"
)
@XmlEnum
public enum LatencySensitivitySensitivityLevel {
   @XmlEnumValue("low")
   LOW("low"),
   @XmlEnumValue("normal")
   NORMAL("normal"),
   @XmlEnumValue("medium")
   MEDIUM("medium"),
   @XmlEnumValue("high")
   HIGH("high"),
   @XmlEnumValue("custom")
   CUSTOM("custom");

   private final String value;

   private LatencySensitivitySensitivityLevel(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static LatencySensitivitySensitivityLevel fromValue(String var0) {
      LatencySensitivitySensitivityLevel[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         LatencySensitivitySensitivityLevel var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

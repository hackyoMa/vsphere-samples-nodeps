package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HealthUpdateInfoComponentType"
)
@XmlEnum
public enum HealthUpdateInfoComponentType {
   @XmlEnumValue("Memory")
   MEMORY("Memory"),
   @XmlEnumValue("Power")
   POWER("Power"),
   @XmlEnumValue("Fan")
   FAN("Fan"),
   @XmlEnumValue("Network")
   NETWORK("Network"),
   @XmlEnumValue("Storage")
   STORAGE("Storage");

   private final String value;

   private HealthUpdateInfoComponentType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HealthUpdateInfoComponentType fromValue(String var0) {
      HealthUpdateInfoComponentType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HealthUpdateInfoComponentType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

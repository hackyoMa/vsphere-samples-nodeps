package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostNumericSensorType"
)
@XmlEnum
public enum HostNumericSensorType {
   @XmlEnumValue("fan")
   FAN("fan"),
   @XmlEnumValue("power")
   POWER("power"),
   @XmlEnumValue("temperature")
   TEMPERATURE("temperature"),
   @XmlEnumValue("voltage")
   VOLTAGE("voltage"),
   @XmlEnumValue("other")
   OTHER("other"),
   @XmlEnumValue("processor")
   PROCESSOR("processor"),
   @XmlEnumValue("memory")
   MEMORY("memory"),
   @XmlEnumValue("storage")
   STORAGE("storage"),
   @XmlEnumValue("systemBoard")
   SYSTEM_BOARD("systemBoard"),
   @XmlEnumValue("battery")
   BATTERY("battery"),
   @XmlEnumValue("bios")
   BIOS("bios"),
   @XmlEnumValue("cable")
   CABLE("cable"),
   @XmlEnumValue("watchdog")
   WATCHDOG("watchdog");

   private final String value;

   private HostNumericSensorType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostNumericSensorType fromValue(String var0) {
      HostNumericSensorType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostNumericSensorType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostNumericSensorHealthState"
)
@XmlEnum
public enum HostNumericSensorHealthState {
   @XmlEnumValue("unknown")
   UNKNOWN("unknown"),
   @XmlEnumValue("green")
   GREEN("green"),
   @XmlEnumValue("yellow")
   YELLOW("yellow"),
   @XmlEnumValue("red")
   RED("red");

   private final String value;

   private HostNumericSensorHealthState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostNumericSensorHealthState fromValue(String var0) {
      HostNumericSensorHealthState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostNumericSensorHealthState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

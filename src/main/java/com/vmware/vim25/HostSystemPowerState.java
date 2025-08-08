package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostSystemPowerState"
)
@XmlEnum
public enum HostSystemPowerState {
   @XmlEnumValue("poweredOn")
   POWERED_ON("poweredOn"),
   @XmlEnumValue("poweredOff")
   POWERED_OFF("poweredOff"),
   @XmlEnumValue("standBy")
   STAND_BY("standBy"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown");

   private final String value;

   private HostSystemPowerState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostSystemPowerState fromValue(String var0) {
      HostSystemPowerState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostSystemPowerState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

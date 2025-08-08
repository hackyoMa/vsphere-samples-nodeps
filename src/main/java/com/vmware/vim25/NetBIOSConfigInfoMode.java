package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "NetBIOSConfigInfoMode"
)
@XmlEnum
public enum NetBIOSConfigInfoMode {
   @XmlEnumValue("unknown")
   UNKNOWN("unknown"),
   @XmlEnumValue("enabled")
   ENABLED("enabled"),
   @XmlEnumValue("disabled")
   DISABLED("disabled"),
   @XmlEnumValue("enabledViaDHCP")
   ENABLED_VIA_DHCP("enabledViaDHCP");

   private final String value;

   private NetBIOSConfigInfoMode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static NetBIOSConfigInfoMode fromValue(String var0) {
      NetBIOSConfigInfoMode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         NetBIOSConfigInfoMode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

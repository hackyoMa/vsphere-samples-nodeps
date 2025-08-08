package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostHardwareElementStatus"
)
@XmlEnum
public enum HostHardwareElementStatus {
   @XmlEnumValue("Unknown")
   UNKNOWN("Unknown"),
   @XmlEnumValue("Green")
   GREEN("Green"),
   @XmlEnumValue("Yellow")
   YELLOW("Yellow"),
   @XmlEnumValue("Red")
   RED("Red");

   private final String value;

   private HostHardwareElementStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostHardwareElementStatus fromValue(String var0) {
      HostHardwareElementStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostHardwareElementStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "CannotPowerOffVmInClusterOperation"
)
@XmlEnum
public enum CannotPowerOffVmInClusterOperation {
   @XmlEnumValue("suspend")
   SUSPEND("suspend"),
   @XmlEnumValue("powerOff")
   POWER_OFF("powerOff"),
   @XmlEnumValue("guestShutdown")
   GUEST_SHUTDOWN("guestShutdown"),
   @XmlEnumValue("guestSuspend")
   GUEST_SUSPEND("guestSuspend");

   private final String value;

   private CannotPowerOffVmInClusterOperation(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static CannotPowerOffVmInClusterOperation fromValue(String var0) {
      CannotPowerOffVmInClusterOperation[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         CannotPowerOffVmInClusterOperation var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

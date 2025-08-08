package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VAppAutoStartAction"
)
@XmlEnum
public enum VAppAutoStartAction {
   @XmlEnumValue("none")
   NONE("none"),
   @XmlEnumValue("powerOn")
   POWER_ON("powerOn"),
   @XmlEnumValue("powerOff")
   POWER_OFF("powerOff"),
   @XmlEnumValue("guestShutdown")
   GUEST_SHUTDOWN("guestShutdown"),
   @XmlEnumValue("suspend")
   SUSPEND("suspend");

   private final String value;

   private VAppAutoStartAction(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VAppAutoStartAction fromValue(String var0) {
      VAppAutoStartAction[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VAppAutoStartAction var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

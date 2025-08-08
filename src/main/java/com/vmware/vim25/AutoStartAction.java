package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "AutoStartAction"
)
@XmlEnum
public enum AutoStartAction {
   @XmlEnumValue("none")
   NONE("none"),
   @XmlEnumValue("systemDefault")
   SYSTEM_DEFAULT("systemDefault"),
   @XmlEnumValue("powerOn")
   POWER_ON("powerOn"),
   @XmlEnumValue("powerOff")
   POWER_OFF("powerOff"),
   @XmlEnumValue("guestShutdown")
   GUEST_SHUTDOWN("guestShutdown"),
   @XmlEnumValue("suspend")
   SUSPEND("suspend");

   private final String value;

   private AutoStartAction(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static AutoStartAction fromValue(String var0) {
      AutoStartAction[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         AutoStartAction var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

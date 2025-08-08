package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "MultipathState"
)
@XmlEnum
public enum MultipathState {
   @XmlEnumValue("standby")
   STANDBY("standby"),
   @XmlEnumValue("active")
   ACTIVE("active"),
   @XmlEnumValue("disabled")
   DISABLED("disabled"),
   @XmlEnumValue("dead")
   DEAD("dead"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown");

   private final String value;

   private MultipathState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static MultipathState fromValue(String var0) {
      MultipathState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         MultipathState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

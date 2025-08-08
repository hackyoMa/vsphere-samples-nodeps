package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostLockdownMode"
)
@XmlEnum
public enum HostLockdownMode {
   @XmlEnumValue("lockdownDisabled")
   LOCKDOWN_DISABLED("lockdownDisabled"),
   @XmlEnumValue("lockdownNormal")
   LOCKDOWN_NORMAL("lockdownNormal"),
   @XmlEnumValue("lockdownStrict")
   LOCKDOWN_STRICT("lockdownStrict");

   private final String value;

   private HostLockdownMode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostLockdownMode fromValue(String var0) {
      HostLockdownMode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostLockdownMode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

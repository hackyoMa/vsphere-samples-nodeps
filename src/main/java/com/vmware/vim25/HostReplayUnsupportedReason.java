package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostReplayUnsupportedReason"
)
@XmlEnum
public enum HostReplayUnsupportedReason {
   @XmlEnumValue("incompatibleProduct")
   INCOMPATIBLE_PRODUCT("incompatibleProduct"),
   @XmlEnumValue("incompatibleCpu")
   INCOMPATIBLE_CPU("incompatibleCpu"),
   @XmlEnumValue("hvDisabled")
   HV_DISABLED("hvDisabled"),
   @XmlEnumValue("cpuidLimitSet")
   CPUID_LIMIT_SET("cpuidLimitSet"),
   @XmlEnumValue("oldBIOS")
   OLD_BIOS("oldBIOS"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown");

   private final String value;

   private HostReplayUnsupportedReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostReplayUnsupportedReason fromValue(String var0) {
      HostReplayUnsupportedReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostReplayUnsupportedReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

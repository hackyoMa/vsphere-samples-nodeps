package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostCapabilityVmDirectPathGen2UnsupportedReason"
)
@XmlEnum
public enum HostCapabilityVmDirectPathGen2UnsupportedReason {
   @XmlEnumValue("hostNptIncompatibleProduct")
   HOST_NPT_INCOMPATIBLE_PRODUCT("hostNptIncompatibleProduct"),
   @XmlEnumValue("hostNptIncompatibleHardware")
   HOST_NPT_INCOMPATIBLE_HARDWARE("hostNptIncompatibleHardware"),
   @XmlEnumValue("hostNptDisabled")
   HOST_NPT_DISABLED("hostNptDisabled");

   private final String value;

   private HostCapabilityVmDirectPathGen2UnsupportedReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostCapabilityVmDirectPathGen2UnsupportedReason fromValue(String var0) {
      HostCapabilityVmDirectPathGen2UnsupportedReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostCapabilityVmDirectPathGen2UnsupportedReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

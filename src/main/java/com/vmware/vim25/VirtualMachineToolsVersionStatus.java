package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineToolsVersionStatus"
)
@XmlEnum
public enum VirtualMachineToolsVersionStatus {
   @XmlEnumValue("guestToolsNotInstalled")
   GUEST_TOOLS_NOT_INSTALLED("guestToolsNotInstalled"),
   @XmlEnumValue("guestToolsNeedUpgrade")
   GUEST_TOOLS_NEED_UPGRADE("guestToolsNeedUpgrade"),
   @XmlEnumValue("guestToolsCurrent")
   GUEST_TOOLS_CURRENT("guestToolsCurrent"),
   @XmlEnumValue("guestToolsUnmanaged")
   GUEST_TOOLS_UNMANAGED("guestToolsUnmanaged"),
   @XmlEnumValue("guestToolsTooOld")
   GUEST_TOOLS_TOO_OLD("guestToolsTooOld"),
   @XmlEnumValue("guestToolsSupportedOld")
   GUEST_TOOLS_SUPPORTED_OLD("guestToolsSupportedOld"),
   @XmlEnumValue("guestToolsSupportedNew")
   GUEST_TOOLS_SUPPORTED_NEW("guestToolsSupportedNew"),
   @XmlEnumValue("guestToolsTooNew")
   GUEST_TOOLS_TOO_NEW("guestToolsTooNew"),
   @XmlEnumValue("guestToolsBlacklisted")
   GUEST_TOOLS_BLACKLISTED("guestToolsBlacklisted");

   private final String value;

   private VirtualMachineToolsVersionStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineToolsVersionStatus fromValue(String var0) {
      VirtualMachineToolsVersionStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineToolsVersionStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

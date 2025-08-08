package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineGuestOsFamily"
)
@XmlEnum
public enum VirtualMachineGuestOsFamily {
   @XmlEnumValue("windowsGuest")
   WINDOWS_GUEST("windowsGuest"),
   @XmlEnumValue("linuxGuest")
   LINUX_GUEST("linuxGuest"),
   @XmlEnumValue("netwareGuest")
   NETWARE_GUEST("netwareGuest"),
   @XmlEnumValue("solarisGuest")
   SOLARIS_GUEST("solarisGuest"),
   @XmlEnumValue("darwinGuestFamily")
   DARWIN_GUEST_FAMILY("darwinGuestFamily"),
   @XmlEnumValue("otherGuestFamily")
   OTHER_GUEST_FAMILY("otherGuestFamily");

   private final String value;

   private VirtualMachineGuestOsFamily(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineGuestOsFamily fromValue(String var0) {
      VirtualMachineGuestOsFamily[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineGuestOsFamily var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

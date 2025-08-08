package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostProfileManagerTaskListRequirement"
)
@XmlEnum
public enum HostProfileManagerTaskListRequirement {
   @XmlEnumValue("maintenanceModeRequired")
   MAINTENANCE_MODE_REQUIRED("maintenanceModeRequired"),
   @XmlEnumValue("rebootRequired")
   REBOOT_REQUIRED("rebootRequired");

   private final String value;

   private HostProfileManagerTaskListRequirement(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostProfileManagerTaskListRequirement fromValue(String var0) {
      HostProfileManagerTaskListRequirement[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostProfileManagerTaskListRequirement var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

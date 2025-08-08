package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "PhysicalNicResourcePoolSchedulerDisallowedReason"
)
@XmlEnum
public enum PhysicalNicResourcePoolSchedulerDisallowedReason {
   @XmlEnumValue("userOptOut")
   USER_OPT_OUT("userOptOut"),
   @XmlEnumValue("hardwareUnsupported")
   HARDWARE_UNSUPPORTED("hardwareUnsupported");

   private final String value;

   private PhysicalNicResourcePoolSchedulerDisallowedReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static PhysicalNicResourcePoolSchedulerDisallowedReason fromValue(String var0) {
      PhysicalNicResourcePoolSchedulerDisallowedReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         PhysicalNicResourcePoolSchedulerDisallowedReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

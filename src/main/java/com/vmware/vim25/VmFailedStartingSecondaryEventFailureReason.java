package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VmFailedStartingSecondaryEventFailureReason"
)
@XmlEnum
public enum VmFailedStartingSecondaryEventFailureReason {
   @XmlEnumValue("incompatibleHost")
   INCOMPATIBLE_HOST("incompatibleHost"),
   @XmlEnumValue("loginFailed")
   LOGIN_FAILED("loginFailed"),
   @XmlEnumValue("registerVmFailed")
   REGISTER_VM_FAILED("registerVmFailed"),
   @XmlEnumValue("migrateFailed")
   MIGRATE_FAILED("migrateFailed");

   private final String value;

   private VmFailedStartingSecondaryEventFailureReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VmFailedStartingSecondaryEventFailureReason fromValue(String var0) {
      VmFailedStartingSecondaryEventFailureReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VmFailedStartingSecondaryEventFailureReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

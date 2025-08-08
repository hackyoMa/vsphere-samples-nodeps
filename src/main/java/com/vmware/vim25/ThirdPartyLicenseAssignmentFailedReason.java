package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ThirdPartyLicenseAssignmentFailedReason"
)
@XmlEnum
public enum ThirdPartyLicenseAssignmentFailedReason {
   @XmlEnumValue("licenseAssignmentFailed")
   LICENSE_ASSIGNMENT_FAILED("licenseAssignmentFailed"),
   @XmlEnumValue("moduleNotInstalled")
   MODULE_NOT_INSTALLED("moduleNotInstalled");

   private final String value;

   private ThirdPartyLicenseAssignmentFailedReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ThirdPartyLicenseAssignmentFailedReason fromValue(String var0) {
      ThirdPartyLicenseAssignmentFailedReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ThirdPartyLicenseAssignmentFailedReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

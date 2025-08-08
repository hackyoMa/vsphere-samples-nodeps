package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ApplyHostProfileConfigurationResultStatus"
)
@XmlEnum
public enum ApplyHostProfileConfigurationResultStatus {
   @XmlEnumValue("success")
   SUCCESS("success"),
   @XmlEnumValue("failed")
   FAILED("failed"),
   @XmlEnumValue("reboot_failed")
   REBOOT_FAILED("reboot_failed"),
   @XmlEnumValue("stateless_reboot_failed")
   STATELESS_REBOOT_FAILED("stateless_reboot_failed"),
   @XmlEnumValue("check_compliance_failed")
   CHECK_COMPLIANCE_FAILED("check_compliance_failed"),
   @XmlEnumValue("state_not_satisfied")
   STATE_NOT_SATISFIED("state_not_satisfied"),
   @XmlEnumValue("exit_maintenancemode_failed")
   EXIT_MAINTENANCEMODE_FAILED("exit_maintenancemode_failed"),
   @XmlEnumValue("canceled")
   CANCELED("canceled");

   private final String value;

   private ApplyHostProfileConfigurationResultStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ApplyHostProfileConfigurationResultStatus fromValue(String var0) {
      ApplyHostProfileConfigurationResultStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ApplyHostProfileConfigurationResultStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

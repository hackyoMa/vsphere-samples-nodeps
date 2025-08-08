package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostCpuPowerManagementInfoPolicyType"
)
@XmlEnum
public enum HostCpuPowerManagementInfoPolicyType {
   @XmlEnumValue("off")
   OFF("off"),
   @XmlEnumValue("staticPolicy")
   STATIC_POLICY("staticPolicy"),
   @XmlEnumValue("dynamicPolicy")
   DYNAMIC_POLICY("dynamicPolicy");

   private final String value;

   private HostCpuPowerManagementInfoPolicyType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostCpuPowerManagementInfoPolicyType fromValue(String var0) {
      HostCpuPowerManagementInfoPolicyType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostCpuPowerManagementInfoPolicyType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

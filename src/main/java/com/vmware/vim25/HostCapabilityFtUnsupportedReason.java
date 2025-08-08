package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostCapabilityFtUnsupportedReason"
)
@XmlEnum
public enum HostCapabilityFtUnsupportedReason {
   @XmlEnumValue("vMotionNotLicensed")
   V_MOTION_NOT_LICENSED("vMotionNotLicensed"),
   @XmlEnumValue("missingVMotionNic")
   MISSING_V_MOTION_NIC("missingVMotionNic"),
   @XmlEnumValue("missingFTLoggingNic")
   MISSING_FT_LOGGING_NIC("missingFTLoggingNic"),
   @XmlEnumValue("ftNotLicensed")
   FT_NOT_LICENSED("ftNotLicensed"),
   @XmlEnumValue("haAgentIssue")
   HA_AGENT_ISSUE("haAgentIssue"),
   @XmlEnumValue("unsupportedProduct")
   UNSUPPORTED_PRODUCT("unsupportedProduct"),
   @XmlEnumValue("cpuHvUnsupported")
   CPU_HV_UNSUPPORTED("cpuHvUnsupported"),
   @XmlEnumValue("cpuHwmmuUnsupported")
   CPU_HWMMU_UNSUPPORTED("cpuHwmmuUnsupported"),
   @XmlEnumValue("cpuHvDisabled")
   CPU_HV_DISABLED("cpuHvDisabled");

   private final String value;

   private HostCapabilityFtUnsupportedReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostCapabilityFtUnsupportedReason fromValue(String var0) {
      HostCapabilityFtUnsupportedReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostCapabilityFtUnsupportedReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

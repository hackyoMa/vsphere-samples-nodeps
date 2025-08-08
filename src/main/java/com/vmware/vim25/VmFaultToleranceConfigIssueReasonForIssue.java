package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VmFaultToleranceConfigIssueReasonForIssue"
)
@XmlEnum
public enum VmFaultToleranceConfigIssueReasonForIssue {
   @XmlEnumValue("haNotEnabled")
   HA_NOT_ENABLED("haNotEnabled"),
   @XmlEnumValue("moreThanOneSecondary")
   MORE_THAN_ONE_SECONDARY("moreThanOneSecondary"),
   @XmlEnumValue("recordReplayNotSupported")
   RECORD_REPLAY_NOT_SUPPORTED("recordReplayNotSupported"),
   @XmlEnumValue("replayNotSupported")
   REPLAY_NOT_SUPPORTED("replayNotSupported"),
   @XmlEnumValue("templateVm")
   TEMPLATE_VM("templateVm"),
   @XmlEnumValue("multipleVCPU")
   MULTIPLE_VCPU("multipleVCPU"),
   @XmlEnumValue("hostInactive")
   HOST_INACTIVE("hostInactive"),
   @XmlEnumValue("ftUnsupportedHardware")
   FT_UNSUPPORTED_HARDWARE("ftUnsupportedHardware"),
   @XmlEnumValue("ftUnsupportedProduct")
   FT_UNSUPPORTED_PRODUCT("ftUnsupportedProduct"),
   @XmlEnumValue("missingVMotionNic")
   MISSING_V_MOTION_NIC("missingVMotionNic"),
   @XmlEnumValue("missingFTLoggingNic")
   MISSING_FT_LOGGING_NIC("missingFTLoggingNic"),
   @XmlEnumValue("thinDisk")
   THIN_DISK("thinDisk"),
   @XmlEnumValue("verifySSLCertificateFlagNotSet")
   VERIFY_SSL_CERTIFICATE_FLAG_NOT_SET("verifySSLCertificateFlagNotSet"),
   @XmlEnumValue("hasSnapshots")
   HAS_SNAPSHOTS("hasSnapshots"),
   @XmlEnumValue("noConfig")
   NO_CONFIG("noConfig"),
   @XmlEnumValue("ftSecondaryVm")
   FT_SECONDARY_VM("ftSecondaryVm"),
   @XmlEnumValue("hasLocalDisk")
   HAS_LOCAL_DISK("hasLocalDisk"),
   @XmlEnumValue("esxAgentVm")
   ESX_AGENT_VM("esxAgentVm"),
   @XmlEnumValue("video3dEnabled")
   VIDEO_3_D_ENABLED("video3dEnabled"),
   @XmlEnumValue("hasUnsupportedDisk")
   HAS_UNSUPPORTED_DISK("hasUnsupportedDisk"),
   @XmlEnumValue("insufficientBandwidth")
   INSUFFICIENT_BANDWIDTH("insufficientBandwidth"),
   @XmlEnumValue("hasNestedHVConfiguration")
   HAS_NESTED_HV_CONFIGURATION("hasNestedHVConfiguration"),
   @XmlEnumValue("hasVFlashConfiguration")
   HAS_V_FLASH_CONFIGURATION("hasVFlashConfiguration"),
   @XmlEnumValue("unsupportedProduct")
   UNSUPPORTED_PRODUCT("unsupportedProduct"),
   @XmlEnumValue("cpuHvUnsupported")
   CPU_HV_UNSUPPORTED("cpuHvUnsupported"),
   @XmlEnumValue("cpuHwmmuUnsupported")
   CPU_HWMMU_UNSUPPORTED("cpuHwmmuUnsupported"),
   @XmlEnumValue("cpuHvDisabled")
   CPU_HV_DISABLED("cpuHvDisabled"),
   @XmlEnumValue("hasEFIFirmware")
   HAS_EFI_FIRMWARE("hasEFIFirmware"),
   @XmlEnumValue("tooManyVCPUs")
   TOO_MANY_VCP_US("tooManyVCPUs"),
   @XmlEnumValue("tooMuchMemory")
   TOO_MUCH_MEMORY("tooMuchMemory");

   private final String value;

   private VmFaultToleranceConfigIssueReasonForIssue(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VmFaultToleranceConfigIssueReasonForIssue fromValue(String var0) {
      VmFaultToleranceConfigIssueReasonForIssue[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VmFaultToleranceConfigIssueReasonForIssue var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

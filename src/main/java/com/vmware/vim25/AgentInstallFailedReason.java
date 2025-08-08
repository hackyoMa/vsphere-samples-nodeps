package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "AgentInstallFailedReason"
)
@XmlEnum
public enum AgentInstallFailedReason {
   @XmlEnumValue("NotEnoughSpaceOnDevice")
   NOT_ENOUGH_SPACE_ON_DEVICE("NotEnoughSpaceOnDevice"),
   @XmlEnumValue("PrepareToUpgradeFailed")
   PREPARE_TO_UPGRADE_FAILED("PrepareToUpgradeFailed"),
   @XmlEnumValue("AgentNotRunning")
   AGENT_NOT_RUNNING("AgentNotRunning"),
   @XmlEnumValue("AgentNotReachable")
   AGENT_NOT_REACHABLE("AgentNotReachable"),
   @XmlEnumValue("InstallTimedout")
   INSTALL_TIMEDOUT("InstallTimedout"),
   @XmlEnumValue("SignatureVerificationFailed")
   SIGNATURE_VERIFICATION_FAILED("SignatureVerificationFailed"),
   @XmlEnumValue("AgentUploadFailed")
   AGENT_UPLOAD_FAILED("AgentUploadFailed"),
   @XmlEnumValue("AgentUploadTimedout")
   AGENT_UPLOAD_TIMEDOUT("AgentUploadTimedout"),
   @XmlEnumValue("UnknownInstallerError")
   UNKNOWN_INSTALLER_ERROR("UnknownInstallerError");

   private final String value;

   private AgentInstallFailedReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static AgentInstallFailedReason fromValue(String var0) {
      AgentInstallFailedReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         AgentInstallFailedReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

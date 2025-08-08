package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostSystemRemediationStateState"
)
@XmlEnum
public enum HostSystemRemediationStateState {
   @XmlEnumValue("remediationReady")
   REMEDIATION_READY("remediationReady"),
   @XmlEnumValue("precheckRemediationRunning")
   PRECHECK_REMEDIATION_RUNNING("precheckRemediationRunning"),
   @XmlEnumValue("precheckRemediationComplete")
   PRECHECK_REMEDIATION_COMPLETE("precheckRemediationComplete"),
   @XmlEnumValue("precheckRemediationFailed")
   PRECHECK_REMEDIATION_FAILED("precheckRemediationFailed"),
   @XmlEnumValue("remediationRunning")
   REMEDIATION_RUNNING("remediationRunning"),
   @XmlEnumValue("remediationFailed")
   REMEDIATION_FAILED("remediationFailed");

   private final String value;

   private HostSystemRemediationStateState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostSystemRemediationStateState fromValue(String var0) {
      HostSystemRemediationStateState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostSystemRemediationStateState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VmDasBeingResetEventReasonCode"
)
@XmlEnum
public enum VmDasBeingResetEventReasonCode {
   @XmlEnumValue("vmtoolsHeartbeatFailure")
   VMTOOLS_HEARTBEAT_FAILURE("vmtoolsHeartbeatFailure"),
   @XmlEnumValue("appHeartbeatFailure")
   APP_HEARTBEAT_FAILURE("appHeartbeatFailure"),
   @XmlEnumValue("appImmediateResetRequest")
   APP_IMMEDIATE_RESET_REQUEST("appImmediateResetRequest"),
   @XmlEnumValue("vmcpResetApdCleared")
   VMCP_RESET_APD_CLEARED("vmcpResetApdCleared");

   private final String value;

   private VmDasBeingResetEventReasonCode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VmDasBeingResetEventReasonCode fromValue(String var0) {
      VmDasBeingResetEventReasonCode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VmDasBeingResetEventReasonCode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

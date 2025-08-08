package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostDasErrorEventHostDasErrorReason"
)
@XmlEnum
public enum HostDasErrorEventHostDasErrorReason {
   @XmlEnumValue("configFailed")
   CONFIG_FAILED("configFailed"),
   @XmlEnumValue("timeout")
   TIMEOUT("timeout"),
   @XmlEnumValue("communicationInitFailed")
   COMMUNICATION_INIT_FAILED("communicationInitFailed"),
   @XmlEnumValue("healthCheckScriptFailed")
   HEALTH_CHECK_SCRIPT_FAILED("healthCheckScriptFailed"),
   @XmlEnumValue("agentFailed")
   AGENT_FAILED("agentFailed"),
   @XmlEnumValue("agentShutdown")
   AGENT_SHUTDOWN("agentShutdown"),
   @XmlEnumValue("isolationAddressUnpingable")
   ISOLATION_ADDRESS_UNPINGABLE("isolationAddressUnpingable"),
   @XmlEnumValue("other")
   OTHER("other");

   private final String value;

   private HostDasErrorEventHostDasErrorReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostDasErrorEventHostDasErrorReason fromValue(String var0) {
      HostDasErrorEventHostDasErrorReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostDasErrorEventHostDasErrorReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

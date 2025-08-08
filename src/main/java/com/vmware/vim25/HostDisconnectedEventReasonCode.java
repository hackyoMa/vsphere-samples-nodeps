package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostDisconnectedEventReasonCode"
)
@XmlEnum
public enum HostDisconnectedEventReasonCode {
   @XmlEnumValue("sslThumbprintVerifyFailed")
   SSL_THUMBPRINT_VERIFY_FAILED("sslThumbprintVerifyFailed"),
   @XmlEnumValue("licenseExpired")
   LICENSE_EXPIRED("licenseExpired"),
   @XmlEnumValue("agentUpgrade")
   AGENT_UPGRADE("agentUpgrade"),
   @XmlEnumValue("userRequest")
   USER_REQUEST("userRequest"),
   @XmlEnumValue("insufficientLicenses")
   INSUFFICIENT_LICENSES("insufficientLicenses"),
   @XmlEnumValue("agentOutOfDate")
   AGENT_OUT_OF_DATE("agentOutOfDate"),
   @XmlEnumValue("passwordDecryptFailure")
   PASSWORD_DECRYPT_FAILURE("passwordDecryptFailure"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown"),
   @XmlEnumValue("vcVRAMCapacityExceeded")
   VC_VRAM_CAPACITY_EXCEEDED("vcVRAMCapacityExceeded");

   private final String value;

   private HostDisconnectedEventReasonCode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostDisconnectedEventReasonCode fromValue(String var0) {
      HostDisconnectedEventReasonCode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostDisconnectedEventReasonCode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostPatchManagerIntegrityStatus"
)
@XmlEnum
public enum HostPatchManagerIntegrityStatus {
   @XmlEnumValue("validated")
   VALIDATED("validated"),
   @XmlEnumValue("keyNotFound")
   KEY_NOT_FOUND("keyNotFound"),
   @XmlEnumValue("keyRevoked")
   KEY_REVOKED("keyRevoked"),
   @XmlEnumValue("keyExpired")
   KEY_EXPIRED("keyExpired"),
   @XmlEnumValue("digestMismatch")
   DIGEST_MISMATCH("digestMismatch"),
   @XmlEnumValue("notEnoughSignatures")
   NOT_ENOUGH_SIGNATURES("notEnoughSignatures"),
   @XmlEnumValue("validationError")
   VALIDATION_ERROR("validationError");

   private final String value;

   private HostPatchManagerIntegrityStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostPatchManagerIntegrityStatus fromValue(String var0) {
      HostPatchManagerIntegrityStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostPatchManagerIntegrityStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

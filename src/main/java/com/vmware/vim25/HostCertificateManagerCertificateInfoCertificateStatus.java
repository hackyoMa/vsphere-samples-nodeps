package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostCertificateManagerCertificateInfoCertificateStatus"
)
@XmlEnum
public enum HostCertificateManagerCertificateInfoCertificateStatus {
   @XmlEnumValue("unknown")
   UNKNOWN("unknown"),
   @XmlEnumValue("expired")
   EXPIRED("expired"),
   @XmlEnumValue("expiring")
   EXPIRING("expiring"),
   @XmlEnumValue("expiringShortly")
   EXPIRING_SHORTLY("expiringShortly"),
   @XmlEnumValue("expirationImminent")
   EXPIRATION_IMMINENT("expirationImminent"),
   @XmlEnumValue("good")
   GOOD("good");

   private final String value;

   private HostCertificateManagerCertificateInfoCertificateStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostCertificateManagerCertificateInfoCertificateStatus fromValue(String var0) {
      HostCertificateManagerCertificateInfoCertificateStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostCertificateManagerCertificateInfoCertificateStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

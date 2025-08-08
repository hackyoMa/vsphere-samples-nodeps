package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostInternetScsiHbaDigestType"
)
@XmlEnum
public enum HostInternetScsiHbaDigestType {
   @XmlEnumValue("digestProhibited")
   DIGEST_PROHIBITED("digestProhibited"),
   @XmlEnumValue("digestDiscouraged")
   DIGEST_DISCOURAGED("digestDiscouraged"),
   @XmlEnumValue("digestPreferred")
   DIGEST_PREFERRED("digestPreferred"),
   @XmlEnumValue("digestRequired")
   DIGEST_REQUIRED("digestRequired");

   private final String value;

   private HostInternetScsiHbaDigestType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostInternetScsiHbaDigestType fromValue(String var0) {
      HostInternetScsiHbaDigestType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostInternetScsiHbaDigestType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostInternetScsiHbaChapAuthenticationType"
)
@XmlEnum
public enum HostInternetScsiHbaChapAuthenticationType {
   @XmlEnumValue("chapProhibited")
   CHAP_PROHIBITED("chapProhibited"),
   @XmlEnumValue("chapDiscouraged")
   CHAP_DISCOURAGED("chapDiscouraged"),
   @XmlEnumValue("chapPreferred")
   CHAP_PREFERRED("chapPreferred"),
   @XmlEnumValue("chapRequired")
   CHAP_REQUIRED("chapRequired");

   private final String value;

   private HostInternetScsiHbaChapAuthenticationType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostInternetScsiHbaChapAuthenticationType fromValue(String var0) {
      HostInternetScsiHbaChapAuthenticationType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostInternetScsiHbaChapAuthenticationType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

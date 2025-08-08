package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostInternetScsiHbaIscsiIpv6AddressAddressConfigurationType"
)
@XmlEnum
public enum HostInternetScsiHbaIscsiIpv6AddressAddressConfigurationType {
   DHCP("DHCP"),
   @XmlEnumValue("AutoConfigured")
   AUTO_CONFIGURED("AutoConfigured"),
   @XmlEnumValue("Static")
   STATIC("Static"),
   @XmlEnumValue("Other")
   OTHER("Other");

   private final String value;

   private HostInternetScsiHbaIscsiIpv6AddressAddressConfigurationType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostInternetScsiHbaIscsiIpv6AddressAddressConfigurationType fromValue(String var0) {
      HostInternetScsiHbaIscsiIpv6AddressAddressConfigurationType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostInternetScsiHbaIscsiIpv6AddressAddressConfigurationType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

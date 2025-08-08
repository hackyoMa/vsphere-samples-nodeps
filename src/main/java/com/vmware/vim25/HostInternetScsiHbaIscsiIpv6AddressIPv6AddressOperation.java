package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostInternetScsiHbaIscsiIpv6AddressIPv6AddressOperation"
)
@XmlEnum
public enum HostInternetScsiHbaIscsiIpv6AddressIPv6AddressOperation {
   @XmlEnumValue("add")
   ADD("add"),
   @XmlEnumValue("remove")
   REMOVE("remove");

   private final String value;

   private HostInternetScsiHbaIscsiIpv6AddressIPv6AddressOperation(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostInternetScsiHbaIscsiIpv6AddressIPv6AddressOperation fromValue(String var0) {
      HostInternetScsiHbaIscsiIpv6AddressIPv6AddressOperation[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostInternetScsiHbaIscsiIpv6AddressIPv6AddressOperation var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

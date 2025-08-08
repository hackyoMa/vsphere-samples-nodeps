package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostIpConfigIpV6AddressConfigType"
)
@XmlEnum
public enum HostIpConfigIpV6AddressConfigType {
   @XmlEnumValue("other")
   OTHER("other"),
   @XmlEnumValue("manual")
   MANUAL("manual"),
   @XmlEnumValue("dhcp")
   DHCP("dhcp"),
   @XmlEnumValue("linklayer")
   LINKLAYER("linklayer"),
   @XmlEnumValue("random")
   RANDOM("random");

   private final String value;

   private HostIpConfigIpV6AddressConfigType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostIpConfigIpV6AddressConfigType fromValue(String var0) {
      HostIpConfigIpV6AddressConfigType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostIpConfigIpV6AddressConfigType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

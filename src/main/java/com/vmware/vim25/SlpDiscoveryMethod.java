package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "SlpDiscoveryMethod"
)
@XmlEnum
public enum SlpDiscoveryMethod {
   @XmlEnumValue("slpDhcp")
   SLP_DHCP("slpDhcp"),
   @XmlEnumValue("slpAutoUnicast")
   SLP_AUTO_UNICAST("slpAutoUnicast"),
   @XmlEnumValue("slpAutoMulticast")
   SLP_AUTO_MULTICAST("slpAutoMulticast"),
   @XmlEnumValue("slpManual")
   SLP_MANUAL("slpManual");

   private final String value;

   private SlpDiscoveryMethod(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static SlpDiscoveryMethod fromValue(String var0) {
      SlpDiscoveryMethod[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         SlpDiscoveryMethod var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

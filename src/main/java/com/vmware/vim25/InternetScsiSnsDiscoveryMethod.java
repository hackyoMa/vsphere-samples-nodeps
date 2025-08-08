package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "InternetScsiSnsDiscoveryMethod"
)
@XmlEnum
public enum InternetScsiSnsDiscoveryMethod {
   @XmlEnumValue("isnsStatic")
   ISNS_STATIC("isnsStatic"),
   @XmlEnumValue("isnsDhcp")
   ISNS_DHCP("isnsDhcp"),
   @XmlEnumValue("isnsSlp")
   ISNS_SLP("isnsSlp");

   private final String value;

   private InternetScsiSnsDiscoveryMethod(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static InternetScsiSnsDiscoveryMethod fromValue(String var0) {
      InternetScsiSnsDiscoveryMethod[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         InternetScsiSnsDiscoveryMethod var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

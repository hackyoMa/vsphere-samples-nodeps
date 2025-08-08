package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostIpConfigIpV6AddressStatus"
)
@XmlEnum
public enum HostIpConfigIpV6AddressStatus {
   @XmlEnumValue("preferred")
   PREFERRED("preferred"),
   @XmlEnumValue("deprecated")
   DEPRECATED("deprecated"),
   @XmlEnumValue("invalid")
   INVALID("invalid"),
   @XmlEnumValue("inaccessible")
   INACCESSIBLE("inaccessible"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown"),
   @XmlEnumValue("tentative")
   TENTATIVE("tentative"),
   @XmlEnumValue("duplicate")
   DUPLICATE("duplicate");

   private final String value;

   private HostIpConfigIpV6AddressStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostIpConfigIpV6AddressStatus fromValue(String var0) {
      HostIpConfigIpV6AddressStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostIpConfigIpV6AddressStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "NetIpConfigInfoIpAddressStatus"
)
@XmlEnum
public enum NetIpConfigInfoIpAddressStatus {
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

   private NetIpConfigInfoIpAddressStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static NetIpConfigInfoIpAddressStatus fromValue(String var0) {
      NetIpConfigInfoIpAddressStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         NetIpConfigInfoIpAddressStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

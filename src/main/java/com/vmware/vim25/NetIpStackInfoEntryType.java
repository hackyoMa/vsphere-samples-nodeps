package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "NetIpStackInfoEntryType"
)
@XmlEnum
public enum NetIpStackInfoEntryType {
   @XmlEnumValue("other")
   OTHER("other"),
   @XmlEnumValue("invalid")
   INVALID("invalid"),
   @XmlEnumValue("dynamic")
   DYNAMIC("dynamic"),
   @XmlEnumValue("manual")
   MANUAL("manual");

   private final String value;

   private NetIpStackInfoEntryType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static NetIpStackInfoEntryType fromValue(String var0) {
      NetIpStackInfoEntryType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         NetIpStackInfoEntryType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

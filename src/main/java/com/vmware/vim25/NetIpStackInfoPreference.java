package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "NetIpStackInfoPreference"
)
@XmlEnum
public enum NetIpStackInfoPreference {
   @XmlEnumValue("reserved")
   RESERVED("reserved"),
   @XmlEnumValue("low")
   LOW("low"),
   @XmlEnumValue("medium")
   MEDIUM("medium"),
   @XmlEnumValue("high")
   HIGH("high");

   private final String value;

   private NetIpStackInfoPreference(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static NetIpStackInfoPreference fromValue(String var0) {
      NetIpStackInfoPreference[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         NetIpStackInfoPreference var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

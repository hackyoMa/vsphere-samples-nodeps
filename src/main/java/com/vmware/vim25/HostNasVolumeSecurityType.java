package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostNasVolumeSecurityType"
)
@XmlEnum
public enum HostNasVolumeSecurityType {
   AUTH_SYS("AUTH_SYS"),
   @XmlEnumValue("SEC_KRB5")
   SEC_KRB_5("SEC_KRB5"),
   @XmlEnumValue("SEC_KRB5I")
   SEC_KRB_5_I("SEC_KRB5I");

   private final String value;

   private HostNasVolumeSecurityType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostNasVolumeSecurityType fromValue(String var0) {
      HostNasVolumeSecurityType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostNasVolumeSecurityType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

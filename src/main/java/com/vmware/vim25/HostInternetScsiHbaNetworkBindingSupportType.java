package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostInternetScsiHbaNetworkBindingSupportType"
)
@XmlEnum
public enum HostInternetScsiHbaNetworkBindingSupportType {
   @XmlEnumValue("notsupported")
   NOTSUPPORTED("notsupported"),
   @XmlEnumValue("optional")
   OPTIONAL("optional"),
   @XmlEnumValue("required")
   REQUIRED("required");

   private final String value;

   private HostInternetScsiHbaNetworkBindingSupportType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostInternetScsiHbaNetworkBindingSupportType fromValue(String var0) {
      HostInternetScsiHbaNetworkBindingSupportType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostInternetScsiHbaNetworkBindingSupportType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

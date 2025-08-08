package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostInternetScsiHbaStaticTargetTargetDiscoveryMethod"
)
@XmlEnum
public enum HostInternetScsiHbaStaticTargetTargetDiscoveryMethod {
   @XmlEnumValue("staticMethod")
   STATIC_METHOD("staticMethod"),
   @XmlEnumValue("sendTargetMethod")
   SEND_TARGET_METHOD("sendTargetMethod"),
   @XmlEnumValue("slpMethod")
   SLP_METHOD("slpMethod"),
   @XmlEnumValue("isnsMethod")
   ISNS_METHOD("isnsMethod"),
   @XmlEnumValue("unknownMethod")
   UNKNOWN_METHOD("unknownMethod");

   private final String value;

   private HostInternetScsiHbaStaticTargetTargetDiscoveryMethod(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostInternetScsiHbaStaticTargetTargetDiscoveryMethod fromValue(String var0) {
      HostInternetScsiHbaStaticTargetTargetDiscoveryMethod[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostInternetScsiHbaStaticTargetTargetDiscoveryMethod var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

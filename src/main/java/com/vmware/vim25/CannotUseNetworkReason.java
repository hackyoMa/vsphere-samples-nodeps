package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "CannotUseNetworkReason"
)
@XmlEnum
public enum CannotUseNetworkReason {
   @XmlEnumValue("NetworkReservationNotSupported")
   NETWORK_RESERVATION_NOT_SUPPORTED("NetworkReservationNotSupported"),
   @XmlEnumValue("MismatchedNetworkPolicies")
   MISMATCHED_NETWORK_POLICIES("MismatchedNetworkPolicies"),
   @XmlEnumValue("MismatchedDvsVersionOrVendor")
   MISMATCHED_DVS_VERSION_OR_VENDOR("MismatchedDvsVersionOrVendor"),
   @XmlEnumValue("VMotionToUnsupportedNetworkType")
   V_MOTION_TO_UNSUPPORTED_NETWORK_TYPE("VMotionToUnsupportedNetworkType");

   private final String value;

   private CannotUseNetworkReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static CannotUseNetworkReason fromValue(String var0) {
      CannotUseNetworkReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         CannotUseNetworkReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

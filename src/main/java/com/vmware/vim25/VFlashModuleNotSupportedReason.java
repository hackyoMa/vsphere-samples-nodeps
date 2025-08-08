package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VFlashModuleNotSupportedReason"
)
@XmlEnum
public enum VFlashModuleNotSupportedReason {
   @XmlEnumValue("CacheModeNotSupported")
   CACHE_MODE_NOT_SUPPORTED("CacheModeNotSupported"),
   @XmlEnumValue("CacheConsistencyTypeNotSupported")
   CACHE_CONSISTENCY_TYPE_NOT_SUPPORTED("CacheConsistencyTypeNotSupported"),
   @XmlEnumValue("CacheBlockSizeNotSupported")
   CACHE_BLOCK_SIZE_NOT_SUPPORTED("CacheBlockSizeNotSupported"),
   @XmlEnumValue("CacheReservationNotSupported")
   CACHE_RESERVATION_NOT_SUPPORTED("CacheReservationNotSupported"),
   @XmlEnumValue("DiskSizeNotSupported")
   DISK_SIZE_NOT_SUPPORTED("DiskSizeNotSupported");

   private final String value;

   private VFlashModuleNotSupportedReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VFlashModuleNotSupportedReason fromValue(String var0) {
      VFlashModuleNotSupportedReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VFlashModuleNotSupportedReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualDiskVFlashCacheConfigInfoCacheMode"
)
@XmlEnum
public enum VirtualDiskVFlashCacheConfigInfoCacheMode {
   @XmlEnumValue("write_thru")
   WRITE_THRU("write_thru"),
   @XmlEnumValue("write_back")
   WRITE_BACK("write_back");

   private final String value;

   private VirtualDiskVFlashCacheConfigInfoCacheMode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualDiskVFlashCacheConfigInfoCacheMode fromValue(String var0) {
      VirtualDiskVFlashCacheConfigInfoCacheMode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualDiskVFlashCacheConfigInfoCacheMode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

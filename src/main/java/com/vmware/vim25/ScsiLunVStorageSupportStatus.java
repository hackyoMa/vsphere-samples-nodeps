package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ScsiLunVStorageSupportStatus"
)
@XmlEnum
public enum ScsiLunVStorageSupportStatus {
   @XmlEnumValue("vStorageSupported")
   V_STORAGE_SUPPORTED("vStorageSupported"),
   @XmlEnumValue("vStorageUnsupported")
   V_STORAGE_UNSUPPORTED("vStorageUnsupported"),
   @XmlEnumValue("vStorageUnknown")
   V_STORAGE_UNKNOWN("vStorageUnknown");

   private final String value;

   private ScsiLunVStorageSupportStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ScsiLunVStorageSupportStatus fromValue(String var0) {
      ScsiLunVStorageSupportStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ScsiLunVStorageSupportStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

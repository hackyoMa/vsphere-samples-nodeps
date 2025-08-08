package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "vslmVStorageObjectControlFlag"
)
@XmlEnum
public enum VslmVStorageObjectControlFlag {
   @XmlEnumValue("keepAfterDeleteVm")
   KEEP_AFTER_DELETE_VM("keepAfterDeleteVm"),
   @XmlEnumValue("disableRelocation")
   DISABLE_RELOCATION("disableRelocation"),
   @XmlEnumValue("enableChangedBlockTracking")
   ENABLE_CHANGED_BLOCK_TRACKING("enableChangedBlockTracking");

   private final String value;

   private VslmVStorageObjectControlFlag(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VslmVStorageObjectControlFlag fromValue(String var0) {
      VslmVStorageObjectControlFlag[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VslmVStorageObjectControlFlag var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

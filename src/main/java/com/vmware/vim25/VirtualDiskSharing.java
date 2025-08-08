package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualDiskSharing"
)
@XmlEnum
public enum VirtualDiskSharing {
   @XmlEnumValue("sharingNone")
   SHARING_NONE("sharingNone"),
   @XmlEnumValue("sharingMultiWriter")
   SHARING_MULTI_WRITER("sharingMultiWriter");

   private final String value;

   private VirtualDiskSharing(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualDiskSharing fromValue(String var0) {
      VirtualDiskSharing[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualDiskSharing var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualDiskDeltaDiskFormat"
)
@XmlEnum
public enum VirtualDiskDeltaDiskFormat {
   @XmlEnumValue("redoLogFormat")
   REDO_LOG_FORMAT("redoLogFormat"),
   @XmlEnumValue("nativeFormat")
   NATIVE_FORMAT("nativeFormat"),
   @XmlEnumValue("seSparseFormat")
   SE_SPARSE_FORMAT("seSparseFormat");

   private final String value;

   private VirtualDiskDeltaDiskFormat(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualDiskDeltaDiskFormat fromValue(String var0) {
      VirtualDiskDeltaDiskFormat[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualDiskDeltaDiskFormat var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

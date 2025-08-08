package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostDiskPartitionInfoType"
)
@XmlEnum
public enum HostDiskPartitionInfoType {
   @XmlEnumValue("none")
   NONE("none"),
   @XmlEnumValue("vmfs")
   VMFS("vmfs"),
   @XmlEnumValue("linuxNative")
   LINUX_NATIVE("linuxNative"),
   @XmlEnumValue("linuxSwap")
   LINUX_SWAP("linuxSwap"),
   @XmlEnumValue("extended")
   EXTENDED("extended"),
   @XmlEnumValue("ntfs")
   NTFS("ntfs"),
   @XmlEnumValue("vmkDiagnostic")
   VMK_DIAGNOSTIC("vmkDiagnostic"),
   @XmlEnumValue("vffs")
   VFFS("vffs");

   private final String value;

   private HostDiskPartitionInfoType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostDiskPartitionInfoType fromValue(String var0) {
      HostDiskPartitionInfoType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostDiskPartitionInfoType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

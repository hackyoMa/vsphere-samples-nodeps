package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostFileSystemVolumeFileSystemType"
)
@XmlEnum
public enum HostFileSystemVolumeFileSystemType {
   VMFS("VMFS"),
   NFS("NFS"),
   @XmlEnumValue("NFS41")
   NFS_41("NFS41"),
   CIFS("CIFS"),
   @XmlEnumValue("vsan")
   VSAN("vsan"),
   VFFS("VFFS"),
   VVOL("VVOL"),
   PMEM("PMEM"),
   OTHER("OTHER");

   private final String value;

   private HostFileSystemVolumeFileSystemType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostFileSystemVolumeFileSystemType fromValue(String var0) {
      HostFileSystemVolumeFileSystemType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostFileSystemVolumeFileSystemType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

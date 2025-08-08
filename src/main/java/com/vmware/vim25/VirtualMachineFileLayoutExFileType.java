package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineFileLayoutExFileType"
)
@XmlEnum
public enum VirtualMachineFileLayoutExFileType {
   @XmlEnumValue("config")
   CONFIG("config"),
   @XmlEnumValue("extendedConfig")
   EXTENDED_CONFIG("extendedConfig"),
   @XmlEnumValue("diskDescriptor")
   DISK_DESCRIPTOR("diskDescriptor"),
   @XmlEnumValue("diskExtent")
   DISK_EXTENT("diskExtent"),
   @XmlEnumValue("digestDescriptor")
   DIGEST_DESCRIPTOR("digestDescriptor"),
   @XmlEnumValue("digestExtent")
   DIGEST_EXTENT("digestExtent"),
   @XmlEnumValue("diskReplicationState")
   DISK_REPLICATION_STATE("diskReplicationState"),
   @XmlEnumValue("log")
   LOG("log"),
   @XmlEnumValue("stat")
   STAT("stat"),
   @XmlEnumValue("namespaceData")
   NAMESPACE_DATA("namespaceData"),
   @XmlEnumValue("nvram")
   NVRAM("nvram"),
   @XmlEnumValue("snapshotData")
   SNAPSHOT_DATA("snapshotData"),
   @XmlEnumValue("snapshotMemory")
   SNAPSHOT_MEMORY("snapshotMemory"),
   @XmlEnumValue("snapshotList")
   SNAPSHOT_LIST("snapshotList"),
   @XmlEnumValue("snapshotManifestList")
   SNAPSHOT_MANIFEST_LIST("snapshotManifestList"),
   @XmlEnumValue("suspend")
   SUSPEND("suspend"),
   @XmlEnumValue("suspendMemory")
   SUSPEND_MEMORY("suspendMemory"),
   @XmlEnumValue("swap")
   SWAP("swap"),
   @XmlEnumValue("uwswap")
   UWSWAP("uwswap"),
   @XmlEnumValue("core")
   CORE("core"),
   @XmlEnumValue("screenshot")
   SCREENSHOT("screenshot"),
   @XmlEnumValue("ftMetadata")
   FT_METADATA("ftMetadata"),
   @XmlEnumValue("guestCustomization")
   GUEST_CUSTOMIZATION("guestCustomization");

   private final String value;

   private VirtualMachineFileLayoutExFileType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineFileLayoutExFileType fromValue(String var0) {
      VirtualMachineFileLayoutExFileType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineFileLayoutExFileType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

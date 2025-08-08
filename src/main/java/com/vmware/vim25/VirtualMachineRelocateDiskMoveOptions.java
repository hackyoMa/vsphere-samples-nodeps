package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineRelocateDiskMoveOptions"
)
@XmlEnum
public enum VirtualMachineRelocateDiskMoveOptions {
   @XmlEnumValue("moveAllDiskBackingsAndAllowSharing")
   MOVE_ALL_DISK_BACKINGS_AND_ALLOW_SHARING("moveAllDiskBackingsAndAllowSharing"),
   @XmlEnumValue("moveAllDiskBackingsAndDisallowSharing")
   MOVE_ALL_DISK_BACKINGS_AND_DISALLOW_SHARING("moveAllDiskBackingsAndDisallowSharing"),
   @XmlEnumValue("moveChildMostDiskBacking")
   MOVE_CHILD_MOST_DISK_BACKING("moveChildMostDiskBacking"),
   @XmlEnumValue("createNewChildDiskBacking")
   CREATE_NEW_CHILD_DISK_BACKING("createNewChildDiskBacking"),
   @XmlEnumValue("moveAllDiskBackingsAndConsolidate")
   MOVE_ALL_DISK_BACKINGS_AND_CONSOLIDATE("moveAllDiskBackingsAndConsolidate");

   private final String value;

   private VirtualMachineRelocateDiskMoveOptions(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineRelocateDiskMoveOptions fromValue(String var0) {
      VirtualMachineRelocateDiskMoveOptions[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineRelocateDiskMoveOptions var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineMetadataManagerVmMetadataOwnerOwner"
)
@XmlEnum
public enum VirtualMachineMetadataManagerVmMetadataOwnerOwner {
   @XmlEnumValue("ComVmwareVsphereHA")
   COM_VMWARE_VSPHERE_HA("ComVmwareVsphereHA");

   private final String value;

   private VirtualMachineMetadataManagerVmMetadataOwnerOwner(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineMetadataManagerVmMetadataOwnerOwner fromValue(String var0) {
      VirtualMachineMetadataManagerVmMetadataOwnerOwner[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineMetadataManagerVmMetadataOwnerOwner var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}

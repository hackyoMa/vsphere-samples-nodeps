package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineToolsInstallType"
)
@XmlEnum
public enum VirtualMachineToolsInstallType {
   @XmlEnumValue("guestToolsTypeUnknown")
   GUEST_TOOLS_TYPE_UNKNOWN("guestToolsTypeUnknown"),
   @XmlEnumValue("guestToolsTypeMSI")
   GUEST_TOOLS_TYPE_MSI("guestToolsTypeMSI"),
   @XmlEnumValue("guestToolsTypeTar")
   GUEST_TOOLS_TYPE_TAR("guestToolsTypeTar"),
   @XmlEnumValue("guestToolsTypeOSP")
   GUEST_TOOLS_TYPE_OSP("guestToolsTypeOSP"),
   @XmlEnumValue("guestToolsTypeOpenVMTools")
   GUEST_TOOLS_TYPE_OPEN_VM_TOOLS("guestToolsTypeOpenVMTools");

   private final String value;

   private VirtualMachineToolsInstallType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineToolsInstallType fromValue(String var0) {
      VirtualMachineToolsInstallType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineToolsInstallType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
